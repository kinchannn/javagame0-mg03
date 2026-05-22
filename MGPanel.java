import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import javax.swing.*;
import javax.imageio.*;

/**
 * パネルクラス
 */
public class MGPanel extends JPanel {

	private		MGMouseAdapter		mgma		= null;

	private		int					x			= 0;
	private		int					y			= 0;

	private		BufferedImage[]		imagePHs	= null;
	private		int					ph			= 0;

	/**
	 * コンストラクタ
	 */
	public MGPanel() {

		// スーパークラスを呼び出す
		super();

		try{

			// パネルサイズ
			super.setPreferredSize(new Dimension(800, 600));
			// レイアウト設定
			super.setLayout(null);

			// マウスアダプタを生成
			mgma = new MGMouseAdapter();
			// パネルにマウスリスナーを追加する
			super.addMouseListener(mgma);
			super.addMouseMotionListener(mgma);

			// ピコピコハンマーを読み込む
			imagePHs = new BufferedImage[2];
			InputStream is0 = this.getClass().getResourceAsStream("PH00.gif");
			imagePHs[0] = ImageIO.read(is0);
			is0.close();

			InputStream is1 = this.getClass().getResourceAsStream("PH01.gif");
			imagePHs[1] = ImageIO.read(is1);
			is1.close();

		}catch(Exception ex){
			ex.printStackTrace();
			JOptionPane.showMessageDialog(this, "ERROR : " + ex.toString());
		}

	} // end MGPanel

	/**
	 * 描画メソッド.
	 * <pre>
	 * ペイントする必要があるときにこのメソッドを呼び出されます。
	 * </pre>
	 */
	public void paint(Graphics g){

		// 画面を塗りつぶす
		g.setColor(Color.black);
		g.fillRect(0, 0, 800, 600);

		// ピコピコハンマーを描画する
		g.drawImage(imagePHs[ph], x, y, 100, 100, this);

	} // end paint

	/**
	 * マウスアダプタ
	 */
	private class MGMouseAdapter extends MouseAdapter {

		/**
		 * マウスが押された時に呼ばれます
		 */
		public void mousePressed(MouseEvent me){

			// ピコピコハンマー叩く
			ph = 1;
			// 場所を記憶する
			x = me.getX();
			y = me.getY();
			// 描画する
			repaint();

		} //  end mousePressed

		/**
		 * マウスが離された時に呼ばれます
		 */
		public void mouseReleased(MouseEvent me){

			// ピコピコハンマーを上げる
			ph = 0;
			// 場所を記憶する
			x = me.getX();
			y = me.getY();
			// 描画する
			repaint();

		} //  end mouseReleased

		/**
		 * マウスが移動された時に呼ばれます
		 */
		public void mouseMoved(MouseEvent me){

			// 場所を記憶する
			x = me.getX();
			y = me.getY();
			// 描画する
			repaint();

		} //  end mouseMoved

		/**
		 * マウスがドラッグされた時に呼ばれます
		 */
		public void mouseDragged(MouseEvent me){

			// 場所を記憶する
			x = me.getX();
			y = me.getY();
			// 描画する
			repaint();

		} //  end mouseDragged

	} // end MGMouseAdapter

}
