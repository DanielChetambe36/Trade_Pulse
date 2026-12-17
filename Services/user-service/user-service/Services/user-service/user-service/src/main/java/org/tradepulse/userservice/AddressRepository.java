package org.tradepulse.userservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tradepulse.userservice.Address;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AddressRepository
        extends JpaRepository<Address, UUID> {

    List<Address> findByUser(User user);

    Optional<Address> findByUserAndDefaultAddressTrue(
            User user);

}
