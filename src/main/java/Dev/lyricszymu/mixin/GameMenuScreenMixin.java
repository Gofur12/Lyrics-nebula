package Dev.lyricszymu.mixin;

import Dev.lyricszymu.gui.PlayerScreen;
import Dev.lyricszymu.gui.Ui;
import Dev.lyricszymu.gui.UiSounds;
import Dev.lyricszymu.gui.theme.ThemeRenderer;
import Dev.lyricszymu.gui.theme.ZymuVanillaThemeRenderer;
import Dev.lyricszymu.render.Gfx;
import Dev.lyricszymu.util.Col;
import net.minecraft.class_11909;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_433;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_433.class)
public abstract class GameMenuScreenMixin {
   @Shadow
   private boolean field_19319;

   @Inject(method = "method_25420", at = @At("TAIL"), require = 0)
   private void lyricszymu$renderPauseBackdrop(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.field_19319) {
         class_437 var6 = (class_437)(Object)this;
         ZymuVanillaThemeRenderer.renderGameMenuBackdrop(var1, var6.field_22789, var6.field_22790);
      }
   }
   
   @Inject(method = "method_25394", at = @At("TAIL"), require = 0)
   private void lyricszymu$renderMusicLauncher(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      class_437 screen = (class_437)(Object)this;
      float width = 108.0F;
      float height = 22.0F;
      float x = screen.field_22789 - width - 12.0F;
      float y = screen.field_22790 - height - 12.0F;
      boolean hovered = mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height;
      int accent = ThemeRenderer.getAccent();
      int background = hovered ? ThemeRenderer.getSurfaceHoverBg() : ThemeRenderer.getSurfaceBg();
      Gfx.roundGradient(context, x, y, width, height, 7.0F, Col.alpha(background, 0.98F), Col.alpha(ThemeRenderer.getSurfaceAltBg(), 0.98F));
      Gfx.roundOutline(context, x, y, width, height, 7.0F, 0.8F, Col.alpha(accent, 0.9F));
      Gfx.textCentered(context, Ui.tr("lyricszymu.player.pause_button"), Ui.FB, x + width / 2.0F, y + 7.0F, 7.0F, Col.alpha(ThemeRenderer.getTextPrimary(), 1.0F));
   }

   @Inject(method = "method_25402", at = @At("HEAD"), cancellable = true, require = 0)
   private void lyricszymu$openMusicFromPause(class_11909 click, CallbackInfoReturnable<Boolean> cir) {
      if (click != null && click.method_74245() == 0) {
         class_437 screen = (class_437)(Object)this;
         float width = 108.0F;
         float height = 22.0F;
         float x = screen.field_22789 - width - 12.0F;
         float y = screen.field_22790 - height - 12.0F;
         double mouseX = click.comp_4798();
         double mouseY = click.comp_4799();
         if (mouseX >= x && mouseY >= y && mouseX < x + width && mouseY < y + height) {
            UiSounds.play(UiSounds.OPEN, 0.95F);
            class_310.method_1551().method_1507(new PlayerScreen(screen, false, 0));
            cir.setReturnValue(true);
         }
      }
   }
}
