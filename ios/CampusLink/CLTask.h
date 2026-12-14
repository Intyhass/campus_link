#import <Foundation/Foundation.h>

NS_ASSUME_NONNULL_BEGIN

@interface CLTask : NSObject

@property (nonatomic, copy, readonly) NSString *taskId;
@property (nonatomic, copy) NSString *title;
@property (nonatomic, copy) NSString *course;
@property (nonatomic, strong) NSDate *dueDate;










@property (nonatomic, assign, getter=isDone) BOOL done;

- (instancetype)initWithTitle:(NSString *)title
                       course:(NSString *)course
                      dueDate:(NSDate *)dueDate NS_DESIGNATED_INITIALIZER;
- (instancetype)init NS_UNAVAILABLE;

- (NSDictionary<NSString *, id> *)toDictionary;
+ (nullable instancetype)taskFromDictionary:(NSDictionary<NSString *, id> *)dict;

@end

NS_ASSUME_NONNULL_END
