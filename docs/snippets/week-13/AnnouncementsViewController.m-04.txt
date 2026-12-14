#import "AnnouncementsViewController.h"

// Replace with your institution's endpoint.
static NSString * const kFeedURL = @"https://jsonplaceholder.typicode.com/posts?_limit=15";

@interface AnnouncementsViewController ()
@property (nonatomic, copy) NSArray<NSDictionary *> *items;
@end

@implementation AnnouncementsViewController

- (void)viewDidLoad {
    [super viewDidLoad];
    self.title = @"Announcements";
    self.items = @[];

     self.refreshControl = [[UIRefreshControl alloc] init];
     [self.refreshControl addTarget:self
                             action:@selector(loadAnnouncements)
                   forControlEvents:UIControlEventValueChanged];
     [self loadAnnouncements];
}

- (NSString *)cachePath {
    NSString *caches = NSSearchPathForDirectoriesInDomains(
        NSCachesDirectory, NSUserDomainMask, YES).firstObject;
    return [caches stringByAppendingPathComponent:@"announcements.json"];
}

- (void)loadAnnouncements {
    __weak typeof(self) weakSelf = self;
    NSURL *url = [NSURL URLWithString:kFeedURL];

     NSURLSessionDataTask *task = [[NSURLSession sharedSession] dataTaskWithURL:url
         completionHandler:^(NSData *data, NSURLResponse *response, NSError *error) {
             // This block runs on a BACKGROUND queue.
             NSInteger status = [(NSHTTPURLResponse *)response statusCode];
             NSArray *parsed = nil;
             if (!error && status == 200 && data) {
                 id json = [NSJSONSerialization JSONObjectWithData:data options:0 error:nil];
                 if ([json isKindOfClass:[NSArray class]]) {
                     parsed = json;
                     [data writeToFile:[weakSelf cachePath] atomically:YES];
                 }
             }
             // Touch the UI only on the main queue.
             dispatch_async(dispatch_get_main_queue(), ^{
                 [weakSelf finishLoadingWith:parsed];
             });
         }];
     [task resume];
}

- (void)finishLoadingWith:(NSArray *)parsed {
    [self.refreshControl endRefreshing];
    if (parsed) {
        self.items = parsed;
        self.title = @"Announcements";
    } else {
        NSData *cached = [NSData dataWithContentsOfFile:[self cachePath]];
        id json = cached ? [NSJSONSerialization JSONObjectWithData:cached










                                                              options:0
                                                                error:nil] : nil;
           self.items = [json isKindOfClass:[NSArray class]] ? json : @[];
           self.title = @"Announcements (offline)";
       }
       [self.tableView reloadData];
}

#pragma mark - UITableViewDataSource

- (NSInteger)tableView:(UITableView *)tableView numberOfRowsInSection:(NSInteger)section {
    return self.items.count;
}

- (UITableViewCell *)tableView:(UITableView *)tableView
         cellForRowAtIndexPath:(NSIndexPath *)indexPath {
    static NSString *cellId = @"AnnouncementCell";
    UITableViewCell *cell = [tableView dequeueReusableCellWithIdentifier:cellId];
    if (!cell) {
        cell = [[UITableViewCell alloc] initWithStyle:UITableViewCellStyleSubtitle
                                      reuseIdentifier:cellId];
        cell.detailTextLabel.numberOfLines = 3;
        cell.detailTextLabel.textColor = [UIColor secondaryLabelColor];
    }
    NSDictionary *item = self.items[indexPath.row];
    cell.textLabel.text = item[@"title"];
    cell.detailTextLabel.text = item[@"body"];
    return cell;
}

@end
