

public interface DriverRepository extends
        JpaRepository<Driver, UUID>,
        JpaSpecificationExecutor<Driver> {

    Optional<Driver> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Driver> findByCourierId(UUID courierId);

    Page<Driver> findByCourierId(
            UUID courierId,
            Pageable pageable
    );

    Page<Driver> findByActive(
            Boolean active,
            Pageable pageable
    );

    List<Driver> findByAvailability(
            DriverAvailability availability
    );

    Optional<Driver> findByDrivingLicense(String drivingLicense);

    boolean existsByDrivingLicense(String drivingLicense);

}