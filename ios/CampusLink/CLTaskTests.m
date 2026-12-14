#import <XCTest/XCTest.h>
#import "CLTask.h"
#import "NSDate+CLFormat.h"

@interface CLTaskTests : XCTestCase
@end

@implementation CLTaskTests

- (void)testDictionaryRoundTrip {
    NSDate *due = [NSDate dateWithTimeIntervalSince1970:1000];
    CLTask *task = [[CLTask alloc] initWithTitle:@"Write report"
                                          course:@"BBIT 401"
                                         dueDate:due];
    task.done = YES;

        CLTask *copy = [CLTask taskFromDictionary:[task toDictionary]];

        XCTAssertNotNil(copy);
        XCTAssertEqualObjects(copy.taskId, task.taskId);
        XCTAssertEqualObjects(copy.title, @"Write report");
        XCTAssertTrue(copy.isDone);
}

- (void)testMalformedDictionaryReturnsNil {
    XCTAssertNil([CLTask taskFromDictionary:@{ @"title": @123 }]);
}

- (void)testPastDateIsDetected {
    NSDate *yesterday = [[NSDate date] dateByAddingTimeInterval:-24 * 60 * 60];
    XCTAssertTrue([yesterday cl_isPast]);
}

@end
