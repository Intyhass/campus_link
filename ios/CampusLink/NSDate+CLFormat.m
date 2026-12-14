#import "NSDate+CLFormat.h"

@implementation NSDate (CLFormat)

- (NSString *)cl_shortString {
    static NSDateFormatter *formatter = nil;
    static dispatch_once_t once;
    dispatch_once(&once, ^{
        formatter = [[NSDateFormatter alloc] init];
        formatter.dateFormat = @"EEE, d MMM";
    });
    return [formatter stringFromDate:self];
}

- (BOOL)cl_isPast {
    return [self compare:[NSDate date]] == NSOrderedAscending;
}

- (NSInteger)cl_daysFromNow {
    NSCalendar *calendar = [NSCalendar currentCalendar];
    NSDate *from = [calendar startOfDayForDate:[NSDate date]];
    NSDate *to = [calendar startOfDayForDate:self];
    return [calendar components:NSCalendarUnitDay fromDate:from toDate:to options:0].day;
}

@end
