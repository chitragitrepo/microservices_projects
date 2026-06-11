package com.example.demo.streams;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamMapMethodDemo {
    public static void main(String[] args) {

        List<User> userList = new ArrayList<>();
        userList.add(new User(1001, "doremon", "secret", "doremon@gmail.com"));
        userList.add(new User(1002, "nobitha", "secret", "nobitha@gmail.com"));
        userList.add(new User(1003, "shichan", "secret", "shinchan@gmail.com"));
        userList.add(new User(1004, "suzuka", "secret", "suzuka@gmail.com"));
        userList.add(new User(1005, "chutki", "secret", "chutki@gmail.com"));


        //normal way to get the list or adding the user details to the DTO class

        List<UserDTO> userDTO = new ArrayList<>();
        for(User user : userList){
            userDTO.add(new UserDTO(user.getUserId(), user.getUserName(), user.getEmail()));
        }
        List<UserDTO> userDTOS = new ArrayList<>();
        for(User u : userList) {
            userDTOS.add(new UserDTO(u.getUserId(), u.getUserName(), u.getEmail()));
        }

        for(UserDTO userDTOs : userDTO){
            System.out.println(userDTOs);
        }

        //using the stream.map()

        System.out.println("!!!!!!!!!!!!!!!!!!!! using stream().map()!!!!!!!!!!!!!!!!!!!!!!!");
        List<UserDTO> userDtoUsingMap = new ArrayList<>();
        userDtoUsingMap = userList.stream().map(new Function<User, UserDTO>() {
            @Override
            public UserDTO apply(User user) {
                return new UserDTO(user.getUserId(), user.getUserName(), user.getEmail());
            }
        }).collect(Collectors.toList());
        System.out.println(userDtoUsingMap);

        List<UserDTO> u = new ArrayList<>();
        u = userList.stream().map(new Function<User, UserDTO>() {
            @Override
            public UserDTO apply(User user) {
                return new UserDTO(user.getUserId(), user.getUserName(), user.getEmail());
            }
        }).collect(Collectors.toList());


        System.out.println("!!!!!!!!!!!!!!! using lambda in map() method !!!!!!!!!!!");

        //using lambda expression
        userList.stream().map((User user) -> new UserDTO(user.getUserId(), user.getUserName(), user.getEmail()))
                .forEach(userDTO1 -> System.out.println(userDTO1));


        u.stream().map((u1) -> new UserDTO(u1.getUserId(), u1.getUserName(), u1.getEmail()))
                .collect(Collectors.toList()).forEach(System.out::println);
    }
}


@Data
@AllArgsConstructor
@NoArgsConstructor
class UserDTO{
    private int userId;
    private String userName;
    private String email;



}

class User{
    private int userId;
    private String userName;
    private String password;
    private String email;

    public User(int userId, String userName, String password, String email) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.email = email;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}