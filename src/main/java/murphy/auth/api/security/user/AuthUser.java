package murphy.auth.api.security.user;

import java.util.List;

import murphy.auth.api.common.Role;

public record AuthUser(String userId, List<Role> roles, AuthUserType authUserType) {

	public boolean isInternalUser() {
		return authUserType == AuthUserType.INTERNAL;
	}
}
