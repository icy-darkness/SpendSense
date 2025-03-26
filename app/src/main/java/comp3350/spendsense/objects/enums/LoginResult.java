package comp3350.spendsense.objects.enums;

/************************************************************
 * enum LogInResult is used to provide statuses for login
 * depending on whether the login was successful or if
 * some input was invalid
 *
 * SUCCESS - When username and password are both valid
 * WRONG_PASSWORD - When username exists but password does not match
 * ACC_NOT_FOUND - When account does not exist in database
 ************************************************************/
public enum LoginResult {
    SUCCESS, WRONG_PASSWORD, ACC_NOT_FOUND;
}
