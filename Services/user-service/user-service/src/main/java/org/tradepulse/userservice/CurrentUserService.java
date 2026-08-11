package org.tradepulse.userservice;

import org.tradepulse.userservice.User;

import java.util.UUID;

public interface CurrentUserService {

    User getCurrentUser();

    UUID getCurrentUserId();

    String getCurrentUsername();

}
