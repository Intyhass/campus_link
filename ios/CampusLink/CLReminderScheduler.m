#import "CLReminderScheduler.h"
#import <UserNotifications/UserNotifications.h>

@implementation CLReminderScheduler

+ (void)requestPermission {
    UNAuthorizationOptions options = UNAuthorizationOptionAlert | UNAuthorizationOptionSound;
    [[UNUserNotificationCenter currentNotificationCenter]
        requestAuthorizationWithOptions:options










           completionHandler:^(BOOL granted, NSError *error) {
               NSLog(@"Notification permission granted: %d", granted);
           }];
}

+ (void)scheduleReminderForTask:(CLTask *)task afterSeconds:(NSTimeInterval)seconds {
    UNMutableNotificationContent *content = [[UNMutableNotificationContent alloc] init];
    content.title = @"CampusLink reminder";
    content.body = task.title;
    content.sound = [UNNotificationSound defaultSound];

       UNTimeIntervalNotificationTrigger *trigger =
           [UNTimeIntervalNotificationTrigger triggerWithTimeInterval:MAX(seconds, 1)
                                                                repeats:NO];
       UNNotificationRequest *request =
           [UNNotificationRequest requestWithIdentifier:task.taskId
                                                content:content
                                                trigger:trigger];
       [[UNUserNotificationCenter currentNotificationCenter]
           addNotificationRequest:request withCompletionHandler:nil];
}

@end
