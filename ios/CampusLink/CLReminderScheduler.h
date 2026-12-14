#import <Foundation/Foundation.h>
#import "CLTask.h"

@interface CLReminderScheduler : NSObject
+ (void)requestPermission;
+ (void)scheduleReminderForTask:(CLTask *)task afterSeconds:(NSTimeInterval)seconds;
@end
