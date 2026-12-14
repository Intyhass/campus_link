#import "AddTaskViewController.h"

@interface AddTaskViewController ()
@property (nonatomic, strong) UITextField *titleField;
@property (nonatomic, strong) UITextField *courseField;
@property (nonatomic, strong) UIDatePicker *datePicker;
@property (nonatomic, strong) UISwitch *remindSwitch;
@end

@implementation AddTaskViewController

- (void)viewDidLoad {
    [super viewDidLoad];
    self.title = @"New Task";
    self.view.backgroundColor = [UIColor systemGroupedBackgroundColor];
    self.navigationItem.leftBarButtonItem =
        [[UIBarButtonItem alloc] initWithBarButtonSystemItem:UIBarButtonSystemItemCancel
                                                      target:self
                                                      action:@selector(cancelTapped)];
    self.navigationItem.rightBarButtonItem =
        [[UIBarButtonItem alloc] initWithBarButtonSystemItem:UIBarButtonSystemItemSave
                                                      target:self
                                                      action:@selector(saveTapped)];

     self.titleField = [self fieldWithPlaceholder:@"Task title"];
     self.courseField = [self fieldWithPlaceholder:@"Course (for example BBIT 401)"];

     self.datePicker = [[UIDatePicker alloc] init];
     self.datePicker.datePickerMode = UIDatePickerModeDate;
     self.datePicker.preferredDatePickerStyle = UIDatePickerStyleCompact;
     self.datePicker.minimumDate = [NSDate date];

     self.remindSwitch = [[UISwitch alloc] init];
     self.remindSwitch.on = YES;

     UIStackView *form = [[UIStackView alloc] initWithArrangedSubviews:@[
         self.titleField,
         self.courseField,
         [self rowWithText:@"Due date" control:self.datePicker],
         [self rowWithText:@"Remind me" control:self.remindSwitch]
     ]];
     form.axis = UILayoutConstraintAxisVertical;
     form.spacing = 16;
     form.translatesAutoresizingMaskIntoConstraints = NO;
     [self.view addSubview:form];

     UILayoutGuide *safe = self.view.safeAreaLayoutGuide;
     [NSLayoutConstraint activateConstraints:@[
         [form.topAnchor constraintEqualToAnchor:safe.topAnchor constant:24],
         [form.leadingAnchor constraintEqualToAnchor:safe.leadingAnchor constant:16],
         [form.trailingAnchor constraintEqualToAnchor:safe.trailingAnchor constant:-16]
     ]];
}

#pragma mark - View helpers

- (UITextField *)fieldWithPlaceholder:(NSString *)placeholder {
    UITextField *field = [[UITextField alloc] init];
    field.placeholder = placeholder;
    field.borderStyle = UITextBorderStyleRoundedRect;
    field.returnKeyType = UIReturnKeyDone;
    return field;
}

- (UIStackView *)rowWithText:(NSString *)text control:(UIView *)control {
    UILabel *label = [[UILabel alloc] init];
    label.text = text;
    label.font = [UIFont preferredFontForTextStyle:UIFontTextStyleBody];
    label.adjustsFontForContentSizeCategory = YES;

     UIStackView *row = [[UIStackView alloc] initWithArrangedSubviews:@[label, control]];
     row.axis = UILayoutConstraintAxisHorizontal;
     row.distribution = UIStackViewDistributionEqualSpacing;
     row.alignment = UIStackViewAlignmentCenter;










       return row;
}

#pragma mark - Actions

- (void)cancelTapped {
    [self dismissViewControllerAnimated:YES completion:nil];
}

- (void)saveTapped {
    NSCharacterSet *blank = [NSCharacterSet whitespaceAndNewlineCharacterSet];
    NSString *title = [self.titleField.text stringByTrimmingCharactersInSet:blank];
    NSString *course = [self.courseField.text stringByTrimmingCharactersInSet:blank];

       if (title.length == 0) {
           UIAlertController *alert =
               [UIAlertController alertControllerWithTitle:@"Title required"
                                                   message:@"Please enter a task title."
                                            preferredStyle:UIAlertControllerStyleAlert];
           [alert addAction:[UIAlertAction actionWithTitle:@"OK"
                                                     style:UIAlertActionStyleDefault
                                                   handler:nil]];
           [self presentViewController:alert animated:YES completion:nil];
           return;
       }

       CLTask *task = [[CLTask alloc] initWithTitle:title
                                             course:(course.length ? course : @"General")
                                            dueDate:self.datePicker.date];
       [self.delegate addTaskViewController:self
                              didCreateTask:task
                                     remind:self.remindSwitch.isOn];
       [self dismissViewControllerAnimated:YES completion:nil];
}

@end
