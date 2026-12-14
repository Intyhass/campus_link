#import <Foundation/Foundation.h>

NS_ASSUME_NONNULL_BEGIN

@interface NSDate (CLFormat)
- (NSString *)cl_shortString;                   // for example "Mon, 5 Oct"
- (BOOL)cl_isPast;
- (NSInteger)cl_daysFromNow;
@end

NS_ASSUME_NONNULL_END
