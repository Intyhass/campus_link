#import <Foundation/Foundation.h>
#import "CLTask.h"

NS_ASSUME_NONNULL_BEGIN

extern NSNotificationName const CLTaskStoreDidChangeNotification;

@interface CLTaskStore : NSObject

@property (class, nonatomic, readonly) CLTaskStore *shared;
@property (nonatomic, readonly) NSArray<CLTask *> *tasks;   // pending first, by due date

- (void)addTask:(CLTask *)task;
- (void)toggleTask:(CLTask *)task;
- (void)removeTask:(CLTask *)task;
- (NSArray<CLTask *> *)tasksMatching:(BOOL (^)(CLTask *task))predicate;
- (NSUInteger)pendingCount;

@end

NS_ASSUME_NONNULL_END
