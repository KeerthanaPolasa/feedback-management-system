package com.wipro.DataTransferObj;

import lombok.Data;

@Data
public class FeedbackRequest {

    private Integer contentRating;

    private Integer facultyRating;

    private Integer interactionRating;

    private Integer practicalRating;

    private String comments;

    private Long participantId;

    private Long programId;
}