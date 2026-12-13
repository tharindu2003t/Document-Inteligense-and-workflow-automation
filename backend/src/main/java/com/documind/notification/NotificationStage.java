package com.documind.notification;

/** Identify the business step that produced a message for the outbox screen. */
public enum NotificationStage {
    STAGE_1_INTAKE_ACK, STAGE_2_VERIFICATION_DECISION, STAGE_3_HR_CANDIDATE_UPDATE
}
