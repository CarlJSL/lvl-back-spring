package com.example.lvlback.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMemberResponseDTO {
    private String id;
    private String userId;
    private String userName;
    private String userEmail;
    private String projectId;
    private String projectName;
    private String cargoId;
    private String cargoName;
    private LocalDateTime joinedAt;
}
