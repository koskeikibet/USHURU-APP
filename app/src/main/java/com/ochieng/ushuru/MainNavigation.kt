package com.ochieng.ushuru

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ochieng.ushuru.dashboard.DashboardScreen
import com.ochieng.ushuru.dashboard.MyPropertiesScreen
import com.ochieng.ushuru.dashboard.PaymentsScreen
import com.ochieng.ushuru.dashboard.ProfileScreen
import com.ochieng.ushuru.dashboard.ShareholdingScreen
import com.ochieng.ushuru.login.LoginScreen
import com.ochieng.ushuru.login.OtpScreen
import com.ochieng.ushuru.visitor.*

object Routes {
    const val LOGIN = "login"
    const val OTP = "otp"
    const val DASHBOARD = "dashboard"
    const val PROFILE = "profile"
    const val GUEST_DASHBOARD = "guest_dashboard"
    const val PROPERTY_VIEWING = "property_viewing"
    const val SITE_VISITING = "site_visiting"
    const val FAQ = "faq"
    const val MEMBERSHIP = "membership"
    const val MY_PROPERTIES = "my_properties"
    const val PAYMENTS = "payments"
    const val SHAREHOLDING = "shareholding"

}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.OTP)
                },
                onContinueAsGuest = {
                    navController.navigate(Routes.GUEST_DASHBOARD)
                }
            )
        }

        composable(Routes.OTP) {
            OtpScreen(
                onVerifyClick = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onProfileClick = {
                    navController.navigate(Routes.PROFILE)
                },
                onPropertyViewClick = {
                    navController.navigate(Routes.PROPERTY_VIEWING)
                },
                onSiteVisitClick = {
                    navController.navigate(Routes.SITE_VISITING)
                },
                onFaqClick = {
                    navController.navigate(Routes.FAQ)
                },
                onMembershipClick = {
                    navController.navigate(Routes.MEMBERSHIP)
                },
                onMyPropertiesClick = {
                    navController.navigate(Routes.MY_PROPERTIES)
                },
                onShareholdingClick = {
                    navController.navigate(Routes.SHAREHOLDING)
                },
                onPaymentsClick = {
                    navController.navigate(Routes.PAYMENTS)
                },
            )
        }

        composable(Routes.PAYMENTS) {
            PaymentsScreen(onBackClick = { navController.popBackStack() })
        }

        composable(Routes.SHAREHOLDING) {
            ShareholdingScreen(onBackClick = { navController.popBackStack() })
        }


        composable(Routes.MY_PROPERTIES) {
            MyPropertiesScreen(onBackClick = {
                navController.popBackStack()
            })
        }

        composable(Routes.GUEST_DASHBOARD) {
            VisitorDashboardScreen(
                onProfileClick = {
                },
                onPropertyViewClick = {
                    navController.navigate(Routes.PROPERTY_VIEWING)
                },
                onSiteVisitClick = {
                    navController.navigate(Routes.SITE_VISITING)
                },
                onFaqClick = {
                    navController.navigate(Routes.FAQ)
                },
                onMembershipClick = {
                    navController.navigate(Routes.MEMBERSHIP)
                }
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(
                onLogoutClick = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.PROPERTY_VIEWING) {
            PropertyViewingScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.SITE_VISITING) {
            SiteVisitingScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.FAQ) {
            FaqScreen(onBackClick = {
                navController.popBackStack()
            })
        }

        composable(Routes.MEMBERSHIP) { // ✅ New screen
            MembershipInfoScreen(onBackClick = {
                navController.popBackStack()
            })
        }
    }
}
