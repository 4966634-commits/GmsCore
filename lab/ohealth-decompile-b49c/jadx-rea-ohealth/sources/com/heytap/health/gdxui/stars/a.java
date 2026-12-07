package com.heytap.health.gdxui.stars;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.Shape;
import com.badlogic.gdx.physics.box2d.World;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.a4l;
import com.oplus.aiunit.vision.de1;
import com.oplus.aiunit.vision.e9n;
import com.oplus.aiunit.vision.qp7;
import com.oplus.aiunit.vision.sk6;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.wv7;
import com.oplus.aiunit.vision.z3l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\u0018\u0000 )2\u00020\u0001:\u0002\u0011*B1\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010(\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010#\"\u0004\b!\u0010'¨\u0006+"}, d2 = {"Lcom/heytap/health/gdxui/stars/a;", "Lcom/oplus/aiunit/vision/de1;", "Lcom/oplus/aiunit/vision/vo0$b;", "trGetter", "Lcom/oplus/aiunit/vision/z3l;", "sprite", "Lcom/badlogic/gdx/physics/box2d/Body;", TtmlNode.TAG_BODY, "Lcom/badlogic/gdx/physics/box2d/Fixture;", "fixture", "", "isBigStar", "<init>", "(Lcom/oplus/aiunit/vision/vo0$b;Lcom/oplus/aiunit/vision/z3l;Lcom/badlogic/gdx/physics/box2d/Body;Lcom/badlogic/gdx/physics/box2d/Fixture;Z)V", "Lcom/oplus/aiunit/vision/a4l;", "batch", "", "b", "(Lcom/oplus/aiunit/vision/a4l;)V", "Lcom/oplus/aiunit/vision/vo0$b;", "getTrGetter", "()Lcom/oplus/aiunit/vision/vo0$b;", "c", "Lcom/oplus/aiunit/vision/z3l;", "getSprite", "()Lcom/oplus/aiunit/vision/z3l;", "d", "Lcom/badlogic/gdx/physics/box2d/Body;", "()Lcom/badlogic/gdx/physics/box2d/Body;", "e", "Lcom/badlogic/gdx/physics/box2d/Fixture;", "getFixture", "()Lcom/badlogic/gdx/physics/box2d/Fixture;", "f", "Z", "()Z", "g", "_collision", "value", "(Z)V", "collision", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStarSprite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarSprite.kt\ncom/heytap/health/gdxui/stars/StarSprite\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* loaded from: classes10.dex */
public final class a extends de1 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final vo0.b trGetter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final z3l sprite;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Body body;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Fixture fixture;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isBigStar;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean _collision;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/gdxui/stars/a$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/vo0;", "assetManagerHelper", "Lcom/heytap/health/gdxui/stars/a$b;", "b", "(Lcom/oplus/aiunit/vision/vo0;)Lcom/heytap/health/gdxui/stars/a$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "TAG_STAR", "Ljava/lang/String;", "", "SMALL_STAR_WIDTH", UserInfo.SEX_FEMALE, "SMALL_STAR_ACTUAL_RADIUS", "BIG_STAR_WIDTH", "BIG_STAR_ACTUAL_RADIUS", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.gdxui.stars.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull vo0 assetManagerHelper) {
            Intrinsics.checkNotNullParameter(assetManagerHelper, "assetManagerHelper");
            PolygonShape polygonShape = new PolygonShape();
            polygonShape.h(sk6.b(0.33279997f, 8));
            return new b(polygonShape, assetManagerHelper.f("common.atlas", "star_big"), 0.64f, true);
        }

        @NotNull
        public final b b(@NotNull vo0 assetManagerHelper) {
            Intrinsics.checkNotNullParameter(assetManagerHelper, "assetManagerHelper");
            PolygonShape polygonShape = new PolygonShape();
            polygonShape.h(sk6.c(0.2915f, 5, 0.0f, -0.02f));
            return new b(polygonShape, assetManagerHelper.f("common.atlas", "star_small"), 0.53f, false);
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\t\u0010 R\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/gdxui/stars/a$b;", "", "Lcom/badlogic/gdx/physics/box2d/Shape;", "shape", "Lcom/oplus/aiunit/vision/vo0$b;", "trGetter", "", "width", "", "isBigStar", "<init>", "(Lcom/badlogic/gdx/physics/box2d/Shape;Lcom/oplus/aiunit/vision/vo0$b;FZ)V", "Lcom/badlogic/gdx/physics/box2d/World;", "world", "Lcom/heytap/health/gdxui/stars/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/badlogic/gdx/physics/box2d/World;)Lcom/heytap/health/gdxui/stars/a;", "", "b", "()V", "Lcom/badlogic/gdx/physics/box2d/Shape;", "getShape", "()Lcom/badlogic/gdx/physics/box2d/Shape;", "Lcom/oplus/aiunit/vision/vo0$b;", "getTrGetter", "()Lcom/oplus/aiunit/vision/vo0$b;", "c", UserInfo.SEX_FEMALE, "getWidth", "()F", "d", "Z", "()Z", "Lcom/badlogic/gdx/physics/box2d/BodyDef;", "e", "Lcom/badlogic/gdx/physics/box2d/BodyDef;", "getBodyDef", "()Lcom/badlogic/gdx/physics/box2d/BodyDef;", "bodyDef", "Lcom/oplus/aiunit/vision/wv7;", "f", "Lcom/oplus/aiunit/vision/wv7;", "getFixtureDef", "()Lcom/oplus/aiunit/vision/wv7;", "fixtureDef", "gdx_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Shape shape;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final vo0.b trGetter;

        /* renamed from: c, reason: from kotlin metadata */
        public final float width;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean isBigStar;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final BodyDef bodyDef;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final wv7 fixtureDef;

        public b(@NotNull Shape shape, @NotNull vo0.b trGetter, float f, boolean z) {
            Intrinsics.checkNotNullParameter(shape, "shape");
            Intrinsics.checkNotNullParameter(trGetter, "trGetter");
            this.shape = shape;
            this.trGetter = trGetter;
            this.width = f;
            this.isBigStar = z;
            BodyDef bodyDef = new BodyDef();
            this.bodyDef = bodyDef;
            wv7 wv7Var = new wv7();
            this.fixtureDef = wv7Var;
            bodyDef.a = BodyDef.BodyType.DynamicBody;
            wv7Var.a = shape;
            wv7Var.d = 0.5f;
            wv7Var.b = 0.5f;
            wv7Var.c = 0.67f;
            qp7 qp7Var = wv7Var.f;
            qp7Var.a = (short) 1;
            qp7Var.b = (short) 1;
        }

        @NotNull
        public final a a(@NotNull World world) {
            Intrinsics.checkNotNullParameter(world, "world");
            z3l z3lVar = new z3l();
            float f = this.width;
            z3lVar.E(f, f);
            z3lVar.B();
            Vector2 vector2 = this.bodyDef.b;
            Random.Companion companion = Random.INSTANCE;
            vector2.set(((companion.nextFloat() * 0.2f) + 0.4f) * 4.66f, (companion.nextFloat() * 2.33f) + 4.66f);
            this.bodyDef.c = companion.nextFloat() * 2 * 3.1415927f;
            Body bodyB = world.b(this.bodyDef);
            Fixture fixtureB = bodyB.b(this.fixtureDef);
            bodyB.k(companion.nextFloat() * 10.0f);
            vo0.b bVar = this.trGetter;
            Intrinsics.checkNotNull(bodyB);
            Intrinsics.checkNotNull(fixtureB);
            a aVar = new a(bVar, z3lVar, bodyB, fixtureB, this.isBigStar, null);
            bodyB.m(aVar);
            return aVar;
        }

        public final void b() {
            this.shape.dispose();
        }
    }

    public /* synthetic */ a(vo0.b bVar, z3l z3lVar, Body body, Fixture fixture, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, z3lVar, body, fixture, z);
    }

    public final void b(@NotNull a4l batch) {
        e9n e9nVarA;
        Intrinsics.checkNotNullParameter(batch, "batch");
        this.sprite.w(this.body.g().x);
        this.sprite.x(this.body.g().y);
        this.sprite.D(this.body.c() * 57.295776f);
        if (this.sprite.f() == null && (e9nVarA = this.trGetter.a()) != null) {
            this.sprite.i(e9nVarA);
        }
        if (this.sprite.f() != null) {
            this.sprite.k(batch);
        }
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    /* renamed from: d, reason: from getter */
    public final boolean get_collision() {
        return this._collision;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsBigStar() {
        return this.isBigStar;
    }

    public final void f(boolean z) {
        if (z) {
            this.fixture.b().b = (short) (this.fixture.b().b | 2);
        } else {
            this.fixture.b().b = (short) (this.fixture.b().b & ((short) (-3)));
        }
        this._collision = z;
    }

    public a(vo0.b bVar, z3l z3lVar, Body body, Fixture fixture, boolean z) {
        super("star");
        this.trGetter = bVar;
        this.sprite = z3lVar;
        this.body = body;
        this.fixture = fixture;
        this.isBigStar = z;
    }
}
