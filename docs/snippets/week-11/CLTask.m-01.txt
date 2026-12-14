#import "CLTask.h"

@interface CLTask ()
@property (nonatomic, copy, readwrite) NSString *taskId;                // private setter
@end

@implementation CLTask

- (instancetype)initWithTitle:(NSString *)title
                       course:(NSString *)course
                      dueDate:(NSDate *)dueDate {
    self = [super init];
    if (self) {
        _taskId = [[NSUUID UUID] UUIDString];
        _title = [title copy];
        _course = [course copy];
        _dueDate = dueDate;
        _done = NO;
    }
    return self;
}

- (NSDictionary<NSString *, id> *)toDictionary {
    return @{
        @"id": self.taskId,
        @"title": self.title,
        @"course": self.course,
        @"due": @(self.dueDate.timeIntervalSince1970),
        @"done": @(self.isDone)
    };
}

+ (nullable instancetype)taskFromDictionary:(NSDictionary<NSString *, id> *)dict {
    NSString *title = dict[@"title"];
    NSString *course = dict[@"course"];
    NSNumber *due = dict[@"due"];
    if (![title isKindOfClass:[NSString class]] ||
        ![due isKindOfClass:[NSNumber class]]) {
        return nil;                                   // reject malformed data
    }
    NSDate *date = [NSDate dateWithTimeIntervalSince1970:due.doubleValue];
    NSString *safeCourse = [course isKindOfClass:[NSString class]] ? course : @"General";

       CLTask *task = [[CLTask alloc] initWithTitle:title course:safeCourse dueDate:date];
       NSString *savedId = dict[@"id"];
       if ([savedId isKindOfClass:[NSString class]]) { task.taskId = savedId; }
       task.done = [dict[@"done"] boolValue];
       return task;
}

- (NSString *)description {
    return [NSString stringWithFormat:@"<CLTask '%@' (%@) done=%@>",
            self.title, self.course, self.isDone ? @"YES" : @"NO"];
}

@end
