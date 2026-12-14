#import "TasksViewController.h"
#import "AddTaskViewController.h"
#import "CLTaskStore.h"
#import "CLReminderScheduler.h"
#import "NSDate+CLFormat.h"

static NSString * const kCellId = @"TaskCell";

@implementation TasksViewController











- (void)viewDidLoad {
    [super viewDidLoad];
    self.title = @"My Tasks";
    self.navigationItem.rightBarButtonItem =
        [[UIBarButtonItem alloc] initWithBarButtonSystemItem:UIBarButtonSystemItemAdd
                                                      target:self
                                                      action:@selector(addTapped)];
    [[NSNotificationCenter defaultCenter] addObserver:self
                                             selector:@selector(storeChanged:)
                                                 name:CLTaskStoreDidChangeNotification
                                               object:nil];
}

- (void)dealloc {
    [[NSNotificationCenter defaultCenter] removeObserver:self];
}

- (void)storeChanged:(NSNotification *)note {
    [self.tableView reloadData];
}

#pragma mark - Adding a task (replaced by a proper form in Week 13)

- (void)addTapped {
    AddTaskViewController *form = [[AddTaskViewController alloc] init];
    form.delegate = self;
    UINavigationController *nav =
        [[UINavigationController alloc] initWithRootViewController:form];
    [self presentViewController:nav animated:YES completion:nil];
}

- (void)addTaskViewController:(AddTaskViewController *)controller
                didCreateTask:(CLTask *)task
                       remind:(BOOL)remind {
    [CLTaskStore.shared addTask:task];
    if (remind) {
        // Twelve hours before the due date, but at least 10 seconds from now.
        NSTimeInterval lead = [task.dueDate timeIntervalSinceNow] - 12 * 60 * 60;
        [CLReminderScheduler scheduleReminderForTask:task afterSeconds:MAX(lead, 10)];
    }
}];
    [alert addTextFieldWithConfigurationHandler:^(UITextField *field) {
        field.placeholder = @"Course (for example BBIT 401)";
    }];

     __weak UIAlertController *weakAlert = alert;      // avoid a retain cycle
     [alert addAction:[UIAlertAction actionWithTitle:@"Cancel"
                                               style:UIAlertActionStyleCancel
                                             handler:nil]];
     [alert addAction:[UIAlertAction actionWithTitle:@"Add"
                                               style:UIAlertActionStyleDefault
                                             handler:^(UIAlertAction *action) {
         NSCharacterSet *blank = [NSCharacterSet whitespaceAndNewlineCharacterSet];
         NSString *title = [weakAlert.textFields[0].text stringByTrimmingCharactersInSet:blank];
         NSString *course = [weakAlert.textFields[1].text stringByTrimmingCharactersInSet:blank];
         if (title.length == 0) { return; }

          NSDate *due = [[NSDate date] dateByAddingTimeInterval:24 * 60 * 60];
          CLTask *task = [[CLTask alloc] initWithTitle:title
                                                course:(course.length ? course : @"General")
                                               dueDate:due];
          [CLTaskStore.shared addTask:task];
          // Demo: remind after 10 seconds. A real app would use the due date.
          [CLReminderScheduler scheduleReminderForTask:task afterSeconds:10];
     }]];
     [self presentViewController:alert animated:YES completion:nil];
}

#pragma mark - UITableViewDataSource

- (NSInteger)tableView:(UITableView *)tableView numberOfRowsInSection:(NSInteger)section {
    return CLTaskStore.shared.tasks.count;
}

- (UITableViewCell *)tableView:(UITableView *)tableView
         cellForRowAtIndexPath:(NSIndexPath *)indexPath {
    UITableViewCell *cell = [tableView dequeueReusableCellWithIdentifier:kCellId];
    if (!cell) {
        cell = [[UITableViewCell alloc] initWithStyle:UITableViewCellStyleSubtitle
                                      reuseIdentifier:kCellId];
    }
    CLTask *task = CLTaskStore.shared.tasks[indexPath.row];
    cell.textLabel.text = task.title;
    cell.detailTextLabel.text = [NSString stringWithFormat:@"%@ | Due %@",
                                 task.course, [task.dueDate cl_shortString]];
    cell.detailTextLabel.textColor = [UIColor secondaryLabelColor];









       cell.accessoryType = task.isDone ? UITableViewCellAccessoryCheckmark
                                        : UITableViewCellAccessoryNone;
       return cell;
}

- (void)tableView:(UITableView *)tableView
    commitEditingStyle:(UITableViewCellEditingStyle)editingStyle
     forRowAtIndexPath:(NSIndexPath *)indexPath {
    if (editingStyle == UITableViewCellEditingStyleDelete) {
        [CLTaskStore.shared removeTask:CLTaskStore.shared.tasks[indexPath.row]];
    }
}

#pragma mark - UITableViewDelegate

- (void)tableView:(UITableView *)tableView didSelectRowAtIndexPath:(NSIndexPath *)indexPath {
    [CLTaskStore.shared toggleTask:CLTaskStore.shared.tasks[indexPath.row]];
    [tableView deselectRowAtIndexPath:indexPath animated:YES];
}

@end
