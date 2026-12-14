#import "AppDelegate.h"
#import <UserNotifications/UserNotifications.h>
#import "CLReminderScheduler.h"

@interface AppDelegate () <UNUserNotificationCenterDelegate>
@end
@implementation AppDelegate

- (BOOL)application:(UIApplication *)application
    didFinishLaunchingWithOptions:(NSDictionary *)launchOptions {
    UNUserNotificationCenter.currentNotificationCenter.delegate = self;
    [CLReminderScheduler requestPermission];
    return YES;
}

// Without this method iOS hides notifications while the app is in the foreground.
- (void)userNotificationCenter:(UNUserNotificationCenter *)center
       willPresentNotification:(UNNotification *)notification
         withCompletionHandler:(void (^)(UNNotificationPresentationOptions))handler {
    handler(UNNotificationPresentationOptionBanner | UNNotificationPresentationOptionSound);
}
@end
