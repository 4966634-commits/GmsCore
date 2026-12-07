package io.grpc;

/* loaded from: classes12.dex */
public abstract class ManagedChannelProvider {

    public static final class ProviderNotFoundException extends RuntimeException {
        private static final long serialVersionUID = 1;

        public ProviderNotFoundException(String str) {
            super(str);
        }
    }
}
