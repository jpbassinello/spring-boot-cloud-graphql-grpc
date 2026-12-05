package br.com.jpbassinello.sbcgg.graphql.gateway.adapter.in;

import br.com.jpbassinello.sbcgg.graphql.gateway.application.port.out.LoadUserPort;
import br.com.jpbassinello.sbcgg.graphql.gateway.domain.types.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoggedUserLoader {

  private final LoadUserPort loadUserPort;

  public User load() {
    var authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
      return null;
    }
    var email = jwt.getClaimAsString("preferred_username");
    if (email == null) {
      return null;
    }
    return loadUserPort.loadUserByEmail(email)
        .orElse(null);
  }

}
