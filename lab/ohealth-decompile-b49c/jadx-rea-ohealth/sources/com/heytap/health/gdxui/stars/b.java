package com.heytap.health.gdxui.stars;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.World;
import com.oplus.aiunit.vision.de1;
import com.oplus.aiunit.vision.qp7;
import com.oplus.aiunit.vision.sk6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/gdxui/stars/b;", "Lcom/oplus/aiunit/vision/de1;", "", "tag", "Lcom/badlogic/gdx/physics/box2d/Body;", TtmlNode.TAG_BODY, "Lcom/badlogic/gdx/physics/box2d/Fixture;", "fixture", "<init>", "(Ljava/lang/String;Lcom/badlogic/gdx/physics/box2d/Body;Lcom/badlogic/gdx/physics/box2d/Fixture;)V", "Lcom/badlogic/gdx/physics/box2d/World;", "world", "", "b", "(Lcom/badlogic/gdx/physics/box2d/World;)V", "Lcom/badlogic/gdx/physics/box2d/Body;", "getBody", "()Lcom/badlogic/gdx/physics/box2d/Body;", "c", "Lcom/badlogic/gdx/physics/box2d/Fixture;", "()Lcom/badlogic/gdx/physics/box2d/Fixture;", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class b extends de1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Body body;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Fixture fixture;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/gdxui/stars/b$a;", "", "<init>", "()V", "Lcom/badlogic/gdx/physics/box2d/World;", "world", "Lcom/heytap/health/gdxui/stars/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/badlogic/gdx/physics/box2d/World;)Lcom/heytap/health/gdxui/stars/b;", "c", "b", "", "TAG_GROUND", "Ljava/lang/String;", "TAG_WRAPPER", "TAG_SENSOR", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.gdxui.stars.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull World world) {
            Intrinsics.checkNotNullParameter(world, "world");
            BodyDef bodyDef = new BodyDef();
            bodyDef.a = BodyDef.BodyType.StaticBody;
            bodyDef.b.set(2.33f, 2.33f);
            Body bodyB = world.b(bodyDef);
            ChainShape chainShape = new ChainShape();
            chainShape.h(sk6.b(2.33f, 30));
            Fixture fixtureA = bodyB.a(chainShape, 0.0f);
            fixtureA.d(0.8f);
            fixtureA.e(0.5f);
            fixtureA.b().a = (short) 2;
            Intrinsics.checkNotNull(bodyB);
            Intrinsics.checkNotNull(fixtureA);
            b bVar = new b("ground", bodyB, fixtureA, null);
            bodyB.m(bVar);
            chainShape.dispose();
            return bVar;
        }

        @NotNull
        public final b b(@NotNull World world) {
            Intrinsics.checkNotNullParameter(world, "world");
            BodyDef bodyDef = new BodyDef();
            bodyDef.a = BodyDef.BodyType.StaticBody;
            bodyDef.b.set(2.33f, 2.33f);
            Body bodyB = world.b(bodyDef);
            CircleShape circleShape = new CircleShape();
            circleShape.b(1.8529999f);
            Fixture fixtureA = bodyB.a(circleShape, 0.0f);
            fixtureA.f(true);
            Intrinsics.checkNotNull(bodyB);
            Intrinsics.checkNotNull(fixtureA);
            b bVar = new b("sensor", bodyB, fixtureA, null);
            bodyB.m(bVar);
            circleShape.dispose();
            return bVar;
        }

        @NotNull
        public final b c(@NotNull World world) {
            Intrinsics.checkNotNullParameter(world, "world");
            BodyDef bodyDef = new BodyDef();
            bodyDef.a = BodyDef.BodyType.StaticBody;
            bodyDef.b.set(2.33f, 4.66f);
            Body bodyB = world.b(bodyDef);
            ChainShape chainShape = new ChainShape();
            chainShape.h(sk6.a(2.33f, 4.66f));
            Fixture fixtureA = bodyB.a(chainShape, 0.0f);
            qp7 qp7VarB = fixtureA.b();
            qp7VarB.a = (short) 1;
            qp7VarB.b = (short) 1;
            Intrinsics.checkNotNull(bodyB);
            Intrinsics.checkNotNull(fixtureA);
            b bVar = new b("wrapper", bodyB, fixtureA, null);
            fixtureA.g(bVar);
            bodyB.m(bVar);
            chainShape.dispose();
            return bVar;
        }

        public Companion() {
        }
    }

    public /* synthetic */ b(String str, Body body, Fixture fixture, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, body, fixture);
    }

    public final void b(@NotNull World world) {
        Intrinsics.checkNotNullParameter(world, "world");
        world.h(this.body);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Fixture getFixture() {
        return this.fixture;
    }

    public b(String str, Body body, Fixture fixture) {
        super(str);
        this.body = body;
        this.fixture = fixture;
    }
}
