package com.firstconnect.ems.domain;

public enum InviteStatus {
    PENDING,           // created but not yet sent
    SENT,              // invite sent to employee
    FORM_SUBMITTED,    // employee filled form + uploaded docs
    UNDER_VERIFICATION,// HR/Compliance checking
    REJECTED,          // failed BGV/docs
    ONBOARDED          // final approval, employee code issued
}
