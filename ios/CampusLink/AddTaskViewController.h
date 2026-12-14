#import <UIKit/UIKit.h>
#import "CLTask.h"

@class AddTaskViewController;

@protocol AddTaskViewControllerDelegate <NSObject>
- (void)addTaskViewController:(AddTaskViewController *)controller
                didCreateTask:(CLTask *)task
                       remind:(BOOL)remind;
@end

@interface AddTaskViewController : UIViewController
@property (nonatomic, weak) id<AddTaskViewControllerDelegate> delegate;
@end
