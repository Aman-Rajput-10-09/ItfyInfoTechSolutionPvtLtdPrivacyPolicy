package org.example.itfyinfosolutionpvtltdprivacypolicy

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp

@Composable
fun App() {
    MaterialTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                val maxWidthDp = with(LocalDensity.current) { maxWidth }
                val isCompact = maxWidthDp < 600.dp

                val containerWidth: Dp =
                    if (isCompact) maxWidthDp else minOf(900.dp, maxWidthDp * 0.9f)

                // Scroll entire content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Card(
                        modifier = Modifier
                            .width(containerWidth)
                            .padding(if (isCompact) 8.dp else 24.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        PolicyContent(isCompact)
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                }
            }
        }
    }
}

@Composable
private fun PolicyContent(isCompact: Boolean) {

    val shortSummary = listOf(
        "We do not sell or share your data with third parties.",
        "We do not collect or track background location.",
        "All data collected is used only for app features."
    )

    val fullPolicyText = """
Privacy Policy — UrDaily
Last Updated: 18/11/2025

UrDaily (“the App”) is developed by Itfy Info Solution Private Limited.
This Privacy Policy explains what information we collect, how we use it, and how we keep it safe.

For any questions, contact: itfyofficial@gmail.com

--------------------------------------------------
1. INFORMATION WE COLLECT
--------------------------------------------------

1.1 Account Information  
We collect the following from Google Login:  
• Name  
• Email address  
• Profile photo (display only)  
Used for authentication and syncing your data.

1.2 Task & Reminder Data  
We collect:  
• Task titles  
• Task descriptions  
• Reminder dates & times  
• Completion status  
Stored securely in Firebase Firestore.  
You may delete tasks individually or request full deletion by email.

1.3 Microphone Access (Voice Input)  
Permission: RECORD_AUDIO  
Used to convert voice commands to text.  
We do NOT store audio or access the mic in background.

1.4 Location Information (Fine Location)  
Permission: ACCESS_FINE_LOCATION  

We use your location for:
a) Location-Based Reminders  
• Trigger reminders while app is open  
• No background location tracking  

b) Login Location History  
We store your location at login to:  
• Display login history  
• Improve security  
• Detect unusual login patterns  

Important:  
• Login history is stored permanently unless you delete your account  
• We do NOT collect background, continuous, or real-time GPS  
• We do NOT sell or share your location  

1.5 Device & Technical Information  
We may collect:  
• Device model  
• OS version  
• App version  
• Crash logs  
• Performance analytics  
Used for app security, stability, and improvement.

--------------------------------------------------
2. HOW WE USE YOUR INFORMATION
--------------------------------------------------

We use your data to:  
• Authenticate your account  
• Sync tasks and reminders  
• Provide voice-to-text features  
• Trigger location reminders  
• Store login location history  
• Improve performance and security  
• Detect suspicious login behavior  
• Send notifications  

We do NOT use your data for ads or selling.

--------------------------------------------------
3. THIRD-PARTY SERVICES
--------------------------------------------------

UrDaily uses:  

3.1 Firebase Authentication  
• For secure Google login  

3.2 Firebase Firestore  
• To store tasks, reminders, login history, and account info  

3.3 Firebase Analytics & Crashlytics (Optional)  
Collects:  
• Anonymous usage data  
• Crash reports  
• Performance metrics  

Firebase Privacy: https://firebase.google.com/support/privacy  
Note: We do NOT use Firebase Storage.

--------------------------------------------------
4. PERMISSIONS WE REQUEST
--------------------------------------------------

ACCESS_FINE_LOCATION – For reminders & login history  
RECORD_AUDIO – For voice-to-text  
POST_NOTIFICATIONS – To deliver reminders  
INTERNET – To sync data  

We request ONLY necessary permissions.

--------------------------------------------------
5. DATA SECURITY
--------------------------------------------------

Your data is protected using:  
• Google Firebase secure infrastructure  
• HTTPS/SSL encrypted communication  
• Strict account-based access  

We do NOT sell, share, or rent your data.

--------------------------------------------------
6. YOUR RIGHTS
--------------------------------------------------

• Delete tasks manually (in-app)  
• Request full account & data deletion  
Email: itfyofficial@gmail.com  
We delete your:  
• Account  
• Tasks  
• Login history  
• All stored information  
Processing time: 7–14 business days  

• Revoke permissions anytime (mic & location)

--------------------------------------------------
7. DATA RETENTION
--------------------------------------------------

• Task data – stored until you delete it  
• Login history – stored permanently unless account is deleted  
• Account data – deleted if you request deletion  
• Analytics data – per Firebase retention policies  

--------------------------------------------------
8. CHILDREN'S PRIVACY
--------------------------------------------------

UrDaily is not for children under 13.  
We do not knowingly collect children's data.

--------------------------------------------------
9. CHANGES TO THIS POLICY
--------------------------------------------------

We may update this policy.  
Changes will appear by updating the “Last Updated” date.

--------------------------------------------------
10. CONTACT US
--------------------------------------------------

Itfy Info Solution Private Limited  
itfyofficial@gmail.com
""".trimIndent()


    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isCompact) 12.dp else 20.dp)
    ) {

        // ---------- MAIN HEADLINE ----------
        Text(
            text = "Privacy Policy",
            fontSize = if (isCompact) 28.sp else 34.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "How UrDaily protects and uses your data",
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = if (isCompact) 15.sp else 18.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        Spacer(modifier = Modifier.height(22.dp))

        // ---------- SUMMARY CARD ----------
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "Quick Summary",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = if (isCompact) 18.sp else 20.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                shortSummary.forEach {
                    Row(
                        modifier = Modifier.padding(bottom = 10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (isCompact) 8.dp else 10.dp)
                                .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(2.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ---------- EXPAND BUTTON ----------
        Text(
            text = if (expanded) "Hide full policy" else "Read full policy",
            style = MaterialTheme.typography.titleSmall.copy(
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = if (isCompact) 15.sp else 17.sp
            ),
            modifier = Modifier
                .clickable { expanded = !expanded }
                .padding(vertical = 6.dp)
        )

        // ---------- EXPANDABLE CONTENT ----------
        AnimatedVisibility(
            visible = expanded,
            enter = androidx.compose.animation.expandVertically(tween(250)),
            exit = androidx.compose.animation.shrinkVertically(tween(200))
        ) {
            Card(
                modifier = Modifier
                    .padding(top = 14.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = fullPolicyText,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = if (isCompact) 14.sp else 16.sp,
                            lineHeight = if (isCompact) 20.sp else 22.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}