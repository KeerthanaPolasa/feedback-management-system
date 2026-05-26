package com.wipro.DataTransferObj;

public class PendingFeedbackDTO {

    private String participantName;

    private String programName;

    public PendingFeedbackDTO(
            String participantName,
            String programName
    ) {

        this.participantName = participantName;

        this.programName = programName;
    }

    public String getParticipantName() {
        return participantName;
    }

    public void setParticipantName(
            String participantName
    ) {
        this.participantName = participantName;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(
            String programName
    ) {
        this.programName = programName;
    }
}