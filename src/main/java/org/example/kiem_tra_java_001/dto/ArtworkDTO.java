package org.example.kiem_tra_java_001.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ArtworkDTO {
    @NotBlank(message = "Không được để trống")
    @Size(min = 5,max = 150,message ="Độ dài kí tự từ 5-150 ký tự")
    private String title;
    @NotBlank(message = "Không được để trống")
    private String artist;
    @PastOrPresent(message = "Không được chọn tương lai")
    private LocalDate date;
}
