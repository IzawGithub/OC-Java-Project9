╔═ Json serialize success ═╗
{
    "error": "EErrorSecurity$Authorisation",
    "status": "FORBIDDEN",
    "value": {
        "expected": [
            "Admin",
            "Organizer"
        ],
        "actual": "Patient"
    },
    "message": "Resource is not available for this user.\n    Expected role: '[Admin, Organizer]'\n    Actual role: 'Patient'"
}
╔═ Json serialize success/logs ═╗
Logger: 'com.medilabosolutions.errors.EErrorSecurity$Authorisation'
    Level: `WARN`
    Message: `Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'`
╔═ ToString ═╗
Resource is not available for this user.
    Expected role: '[Admin, Organizer]'
    Actual role: 'Patient'
╔═ [end of file] ═╗
