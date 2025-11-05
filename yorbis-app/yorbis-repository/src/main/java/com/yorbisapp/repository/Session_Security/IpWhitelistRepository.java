package com.yorbisapp.repository.Session_Security;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;
import com.yorbisapp.entity.Session_Security.IpWhitelist;


@Repository
public interface IpWhitelistRepository extends JpaRepository<IpWhitelist, Long> {
    Optional<IpWhitelist> findByIpAddressAndIsActiveTrue(String ipAddress);

    List<IpWhitelist> findByCustomer(User customer);

    List<IpWhitelist> findByCompany(Company company);

    List<IpWhitelist> findByIsActiveTrue();
}
