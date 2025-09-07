package com.example.sosemergencyalert.utils

object Constants {

    // Emergency Numbers by Country (examples)
    const val EMERGENCY_NUMBER_INTERNATIONAL = "112"
    const val EMERGENCY_NUMBER_US = "911"
    const val EMERGENCY_NUMBER_UK = "999"
    const val EMERGENCY_NUMBER_INDIA = "112"

    // SMS Templates
    const val EMERGENCY_SMS_TEMPLATE = """
        🚨 EMERGENCY ALERT 🚨
        I need immediate help!
        
        My location: %s
        
        Time: %s
        
        This is an automated message from SOS Emergency Alert App.
        Please contact me immediately or call emergency services.
    """

    // Notification IDs
    const val EMERGENCY_NOTIFICATION_ID = 1001
    const val LOCATION_NOTIFICATION_ID = 1002

    // Request Codes
    const val REQUEST_CODE_PERMISSIONS = 100
    const val REQUEST_CODE_CALL_PHONE = 101
    const val REQUEST_CODE_SEND_SMS = 102
    const val REQUEST_CODE_LOCATION = 103

    // Shared Preferences Keys
    const val PREFS_NAME = "sos_emergency_prefs"
    const val KEY_FIRST_LAUNCH = "first_launch"
    const val KEY_USER_NAME = "user_name"
    const val KEY_MEDICAL_INFO = "medical_info"

    // Default Values
    const val DEFAULT_COUNTDOWN_SECONDS = 5
    const val DEFAULT_FLASH_DURATION_MS = 300L
    const val DEFAULT_VIBRATION_PATTERN = "0,500,200,500,200,500"
}