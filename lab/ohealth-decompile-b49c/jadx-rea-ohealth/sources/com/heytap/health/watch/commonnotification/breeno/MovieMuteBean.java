package com.heytap.health.watch.commonnotification.breeno;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class MovieMuteBean extends GeneratedMessageLite<MovieMuteBean, Builder> implements MovieMuteBeanOrBuilder {
    private static final MovieMuteBean DEFAULT_INSTANCE;
    public static final int MOVIENAME_FIELD_NUMBER = 1;
    private static volatile Parser<MovieMuteBean> PARSER;
    private String movieName_ = "";

    /* renamed from: com.heytap.health.watch.commonnotification.breeno.MovieMuteBean$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<MovieMuteBean, Builder> implements MovieMuteBeanOrBuilder {
        public Builder clearMovieName() {
            copyOnWrite();
            ((MovieMuteBean) this.instance).clearMovieName();
            return this;
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.MovieMuteBeanOrBuilder
        public String getMovieName() {
            return ((MovieMuteBean) this.instance).getMovieName();
        }

        @Override // com.heytap.health.watch.commonnotification.breeno.MovieMuteBeanOrBuilder
        public ByteString getMovieNameBytes() {
            return ((MovieMuteBean) this.instance).getMovieNameBytes();
        }

        public Builder setMovieName(String str) {
            copyOnWrite();
            ((MovieMuteBean) this.instance).setMovieName(str);
            return this;
        }

        public Builder setMovieNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((MovieMuteBean) this.instance).setMovieNameBytes(byteString);
            return this;
        }

        private Builder() {
            super(MovieMuteBean.DEFAULT_INSTANCE);
        }
    }

    static {
        MovieMuteBean movieMuteBean = new MovieMuteBean();
        DEFAULT_INSTANCE = movieMuteBean;
        GeneratedMessageLite.registerDefaultInstance(MovieMuteBean.class, movieMuteBean);
    }

    private MovieMuteBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMovieName() {
        this.movieName_ = getDefaultInstance().getMovieName();
    }

    public static MovieMuteBean getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static MovieMuteBean parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MovieMuteBean parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<MovieMuteBean> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMovieName(String str) {
        str.getClass();
        this.movieName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMovieNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.movieName_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new MovieMuteBean();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"movieName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MovieMuteBean> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MovieMuteBean.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.MovieMuteBeanOrBuilder
    public String getMovieName() {
        return this.movieName_;
    }

    @Override // com.heytap.health.watch.commonnotification.breeno.MovieMuteBeanOrBuilder
    public ByteString getMovieNameBytes() {
        return ByteString.copyFromUtf8(this.movieName_);
    }

    public static Builder newBuilder(MovieMuteBean movieMuteBean) {
        return DEFAULT_INSTANCE.createBuilder(movieMuteBean);
    }

    public static MovieMuteBean parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MovieMuteBean parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MovieMuteBean parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MovieMuteBean parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MovieMuteBean parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MovieMuteBean parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MovieMuteBean parseFrom(InputStream inputStream) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MovieMuteBean parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MovieMuteBean parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MovieMuteBean parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MovieMuteBean) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
