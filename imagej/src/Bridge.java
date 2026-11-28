package imagolab;

import ij.IJ;
import ij.ImageJ;
import ij.ImagePlus;
import ij.WindowManager;
import ij.io.FileSaver;
import ij.io.OpenDialog;
import java.io.File;

/** Ponte mínima chamada pelo ImagoLab (JavaScript) via CheerpJ. Só usa Strings. */
public class Bridge {
    public static String start() {
        try {
            if (IJ.getInstance() == null) {
                new ImageJ(null, ImageJ.EMBEDDED);
                OpenDialog.setDefaultDirectory("/files/");
            }
            return "ok:" + IJ.getVersion();
        } catch (Throwable t) { return "erro:" + t; }
    }

    public static String open(String path) {
        try {
            ImagePlus imp = IJ.openImage(path);
            if (imp == null) return "erro:formato não reconhecido pelo ImageJ";
            imp.show();
            return "ok:" + imp.getTitle() + "|" + imp.getBitDepth() + "|" + imp.getWidth() + "x" + imp.getHeight() + "|" + imp.getStackSize();
        } catch (Throwable t) { return "erro:" + t; }
    }

    /** Imagem ativa: título|bits|dimensões, ou vazio. */
    public static String active() {
        ImagePlus imp = WindowManager.getCurrentImage();
        if (imp == null) return "";
        return imp.getTitle() + "|" + imp.getBitDepth() + "|" + imp.getWidth() + "x" + imp.getHeight() + "|" + imp.getStackSize();
    }

    /** Salva a imagem ativa sem alterar o título. kind = tiff | png | pngflat */
    public static String save(String kind, String path) {
        try {
            ImagePlus imp = WindowManager.getCurrentImage();
            if (imp == null) return "erro:nenhuma imagem aberta no ImageJ";
            new File(path).getParentFile().mkdirs();
            boolean ok;
            if (kind.equals("tiff")) {
                ok = imp.getStackSize() > 1 ? new FileSaver(imp).saveAsTiffStack(path) : new FileSaver(imp).saveAsTiff(path);
            } else {
                ImagePlus out = imp.getOverlay() != null || imp.getRoi() != null ? imp.flatten() : imp;
                ok = new FileSaver(out).saveAsPng(path);
            }
            return ok ? "ok:" + imp.getTitle() : "erro:falha ao salvar";
        } catch (Throwable t) { return "erro:" + t; }
    }

    public static String delete(String path) {
        try { return new File(path).delete() ? "ok" : "nada"; } catch (Throwable t) { return "erro:" + t; }
    }

    public static String macro(String code) {
        try { String r = IJ.runMacro(code); return r == null ? "" : r; } catch (Throwable t) { return "erro:" + t; }
    }

    /** Teste local: java -cp ij.jar:bridge.jar imagolab.Bridge in.tif out.tif out.png */
    public static void main(String[] a) {
        System.out.println(start());
        System.out.println(open(a[0]));
        System.out.println(active());
        System.out.println(save("tiff", a[1]));
        System.out.println(save("png", a[2]));
        System.out.println(macro("return d2s(getValue(\"Mean\"),2);"));
        System.exit(0);
    }
}
