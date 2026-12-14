#import "DeviceInfoViewController.h"

@interface DeviceInfoViewController ()
@property (nonatomic, strong) UITextView *textView;
@end

@implementation DeviceInfoViewController

- (void)viewDidLoad {
    [super viewDidLoad];
    self.title = @"Device Info";
    self.view.backgroundColor = [UIColor systemBackgroundColor];

     self.textView = [[UITextView alloc] init];
     self.textView.translatesAutoresizingMaskIntoConstraints = NO;
     self.textView.editable = NO;
     self.textView.backgroundColor = [UIColor clearColor];
     self.textView.font = [UIFont monospacedSystemFontOfSize:14
                                                      weight:UIFontWeightRegular];
     [self.view addSubview:self.textView];

     UILayoutGuide *safe = self.view.safeAreaLayoutGuide;
     [NSLayoutConstraint activateConstraints:@[
         [self.textView.topAnchor constraintEqualToAnchor:safe.topAnchor constant:16],
         [self.textView.leadingAnchor constraintEqualToAnchor:safe.leadingAnchor constant:16],
         [self.textView.trailingAnchor constraintEqualToAnchor:safe.trailingAnchor constant:-16],
         [self.textView.bottomAnchor constraintEqualToAnchor:safe.bottomAnchor constant:-16]
     ]];

     self.textView.text = [self deviceSummary];
}

- (NSString *)deviceSummary {
    UIDevice *device = [UIDevice currentDevice];
    UIScreen *screen = [UIScreen mainScreen];   // deprecated in iOS 16, fine here
    NSProcessInfo *info = [NSProcessInfo processInfo];

     return [NSString stringWithFormat:
         @"=== DEVICE ===\n"
         @"Name      : %@\n"
         @"Model     : %@\n"
         @"System    : %@ %@\n\n"
         @"=== DISPLAY ===\n"
         @"Points    : %.0f x %.0f\n"
         @"Scale     : %.0fx\n\n"
         @"=== RESOURCES ===\n"
         @"CPU cores : %lu\n"
         @"RAM       : %.1f GB\n"
         @"Low power : %@\n",
         device.name, device.model, device.systemName, device.systemVersion,
         screen.bounds.size.width, screen.bounds.size.height, screen.scale,
         (unsigned long)info.activeProcessorCount,
         info.physicalMemory / 1073741824.0,
         info.isLowPowerModeEnabled ? @"YES" : @"NO"];
}










@end
