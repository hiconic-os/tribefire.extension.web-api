package com.braintribe.model.deployment.http.client;

/** Controls retries after the peer closed a connection without an HTTP response. */
public enum NoHttpResponseRetryStrategy implements com.braintribe.model.generic.base.EnumBase<NoHttpResponseRetryStrategy> {
	LEGACY,
	IDEMPOTENT,
	NONE;

	public static final com.braintribe.model.generic.reflection.EnumType<NoHttpResponseRetryStrategy> T =
			com.braintribe.model.generic.reflection.EnumTypes.T(NoHttpResponseRetryStrategy.class);

	@Override
	public com.braintribe.model.generic.reflection.EnumType<NoHttpResponseRetryStrategy> type() {
		return T;
	}
}
