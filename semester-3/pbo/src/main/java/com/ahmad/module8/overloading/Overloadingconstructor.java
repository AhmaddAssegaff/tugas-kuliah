package com.ahmad.module8.overloading;

import java.util.Date;

public class Overloadingconstructor {
  int idUser;
  String userName;
  int level;
  Date lastLogin;

  public Overloadingconstructor() {
  }

  public Overloadingconstructor(int idUser, String userName) {
    this.idUser = idUser;
    this.userName = userName;
  }
}
