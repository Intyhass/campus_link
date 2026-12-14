#import "CLTaskStore.h"

NSNotificationName const CLTaskStoreDidChangeNotification =
    @"CLTaskStoreDidChangeNotification";

@interface CLTaskStore ()
@property (nonatomic, strong) NSMutableArray<CLTask *> *items;
@property (nonatomic, strong) dispatch_queue_t ioQueue;
@end

@implementation CLTaskStore

+ (CLTaskStore *)shared {
    static CLTaskStore *instance = nil;
    static dispatch_once_t once;
    dispatch_once(&once, ^{ instance = [[CLTaskStore alloc] init]; });
    return instance;
}

- (instancetype)init {
    self = [super init];
    if (self) {
        _items = [NSMutableArray array];
        _ioQueue = dispatch_queue_create("com.example.campuslink.io", DISPATCH_QUEUE_SERIAL);
        [self load];
    }
    return self;
}

#pragma mark - Public API

- (NSArray<CLTask *> *)tasks {
    return [self.items sortedArrayUsingComparator:^NSComparisonResult(CLTask *a, CLTask *b) {
        if (a.isDone != b.isDone) {
            return a.isDone ? NSOrderedDescending : NSOrderedAscending;
        }
        return [a.dueDate compare:b.dueDate];
    }];
}

- (void)addTask:(CLTask *)task    { [self.items addObject:task];    [self changed]; }
- (void)removeTask:(CLTask *)task { [self.items removeObject:task]; [self changed]; }

- (void)toggleTask:(CLTask *)task {
    task.done = !task.isDone;
    [self changed];
}

- (NSArray<CLTask *> *)tasksMatching:(BOOL (^)(CLTask *task))predicate {
    NSMutableArray<CLTask *> *result = [NSMutableArray array];
    for (CLTask *task in self.tasks) {
        if (predicate(task)) { [result addObject:task]; }
    }
    return result;
}

- (NSUInteger)pendingCount {
    return [self tasksMatching:^BOOL(CLTask *task) { return !task.isDone; }].count;
}

#pragma mark - Persistence

- (NSString *)filePath {
    NSString *docs = NSSearchPathForDirectoriesInDomains(
        NSDocumentDirectory, NSUserDomainMask, YES).firstObject;
    return [docs stringByAppendingPathComponent:@"tasks.json"];
}

- (void)changed {
    [self save];
    [[NSNotificationCenter defaultCenter]









           postNotificationName:CLTaskStoreDidChangeNotification object:self];
}

- (void)save {
    NSMutableArray *array = [NSMutableArray array];
    for (CLTask *task in self.items) { [array addObject:[task toDictionary]]; }
    NSData *data = [NSJSONSerialization dataWithJSONObject:array options:0 error:nil];
    NSString *path = [self filePath];
    dispatch_async(self.ioQueue, ^{               // disk write off the main thread
        [data writeToFile:path atomically:YES];
    });
}

- (void)load {
    NSData *data = [NSData dataWithContentsOfFile:[self filePath]];
    if (!data) { [self seedSamples]; return; }    // first launch only

       id json = [NSJSONSerialization JSONObjectWithData:data options:0 error:nil];
       if ([json isKindOfClass:[NSArray class]]) {
           for (NSDictionary *dict in json) {
               CLTask *task = [CLTask taskFromDictionary:dict];
               if (task) { [self.items addObject:task]; }
           }
       }
}

- (void)seedSamples {
    NSDate *now = [NSDate date];
    NSTimeInterval day = 24 * 60 * 60;
    [self.items addObject:[[CLTask alloc] initWithTitle:@"Submit BBIT 401 assignment"
        course:@"BBIT 401" dueDate:[now dateByAddingTimeInterval:7 * day]]];
    [self.items addObject:[[CLTask alloc] initWithTitle:@"Prepare for CAT 1"
        course:@"BBIT 401" dueDate:[now dateByAddingTimeInterval:3 * day]]];
    [self.items addObject:[[CLTask alloc] initWithTitle:@"Group presentation slides"
        course:@"General" dueDate:[now dateByAddingTimeInterval:10 * day]]];
}

@end
