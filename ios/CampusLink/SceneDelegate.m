#import "SceneDelegate.h"
#import "AnnouncementsViewController.h"
#import "TasksViewController.h"
#import "DeviceInfoViewController.h"

@implementation SceneDelegate

- (UINavigationController *)navWithRoot:(UIViewController *)root
                                   title:(NSString *)title
                                  symbol:(NSString *)symbol {
    UINavigationController *nav =
        [[UINavigationController alloc] initWithRootViewController:root];
    nav.tabBarItem = [[UITabBarItem alloc] initWithTitle:title
                                                    image:[UIImage systemImageNamed:symbol]
                                            selectedImage:nil];
    return nav;
}

- (void)scene:(UIScene *)scene
    willConnectToSession:(UISceneSession *)session
                 options:(UISceneConnectionOptions *)connectionOptions {
    if (![scene isKindOfClass:[UIWindowScene class]]) { return; }

       UITabBarController *tabs = [[UITabBarController alloc] init];
       tabs.viewControllers = @[
[self navWithRoot:[[AnnouncementsViewController alloc]
                      initWithStyle:UITableViewStylePlain]
            title:@"News" symbol:@"newspaper"],
           [self navWithRoot:[[TasksViewController alloc]
                                 initWithStyle:UITableViewStyleInsetGrouped]
                       title:@"Tasks" symbol:@"checklist"],
           [self navWithRoot:[[DeviceInfoViewController alloc] init]
                       title:@"Device" symbol:@"iphone"]
       ];

       self.window = [[UIWindow alloc] initWithWindowScene:(UIWindowScene *)scene];
       self.window.rootViewController = tabs;
       [self.window makeKeyAndVisible];
}

- (void)sceneDidBecomeActive:(UIScene *)scene { NSLog(@"active"); }
- (void)sceneWillResignActive:(UIScene *)scene { NSLog(@"inactive"); }
- (void)sceneWillEnterForeground:(UIScene *)scene { NSLog(@"foreground"); }
- (void)sceneDidEnterBackground:(UIScene *)scene { NSLog(@"background"); }

@end
