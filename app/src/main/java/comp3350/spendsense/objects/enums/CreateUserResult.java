package comp3350.spendsense.objects.enums;

/************************************************************
 * enum CreateUserResult is used to provide statuses for create account
 * depending on whether the account was created or the user already exists
 * or the passwords was invalid
 *
 * SUCCESS - When username and password are both valid
 * INVALID_PASSWORD - When password does not meet the minimum criteria
 * USER_EXISTS - When account already exists in database
 ************************************************************/
public enum CreateUserResult {
    INVALID_PASSWORD, USER_EXISTS, SUCCESS
}
