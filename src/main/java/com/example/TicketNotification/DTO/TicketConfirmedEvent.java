package com.example.TicketNotification.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class TicketConfirmedEvent implements Serializable {

        private Long ticketId;
        private String eventName;
        private String userEmail;
        private LocalDateTime confirmedAt;
    }

