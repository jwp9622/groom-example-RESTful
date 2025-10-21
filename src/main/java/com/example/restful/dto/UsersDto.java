package com.example.restful.dto;


import com.example.restful.entity.Users;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UsersDto {

    private Long Id;

    @NotNull(message = "이름은 필수입니다.")
    @Size(min=2, max=50, message = "이름은 2자이상 50자까지 가능합니다.")
    private String name;

    @NotBlank(message = "나이는 필수입니다.")
    private String age;

    @NotBlank(message = "이메일은 필수입니다.")
    @Email(message = "유효한 이메일이 아닙니다.")
    private String email;

    //리시트 변화 dto
    public UsersDto(Users hello){
        this.Id =hello.getId();
        this.name = hello.getName();
        this.age = hello.getAge();
        this.email = hello.getEmail();
    }


    public UsersDto fromEntity(Users hello){
        return new UsersDto(Id, name, age, email);
    }

    public Users toEntity(){
        return new Users(Id, name, age, email);
    }

}
