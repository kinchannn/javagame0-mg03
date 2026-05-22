java MGFrame
@echo off
@rem 上のコマンドで動かない場合、下のコマンドに置き換えてみてください。
@rem Java1.5のタイミングで導入されたオプションのようですが、
@rem 描画がおかしい場合（表示されないなど）は、試してみてください。
@rem java -Dsun.java2d.d3d=false MGFrame
@rem
@rem ディスプレイの拡大をしていて、画面が大きくなってしまって見えない時は、
@rem 以下のオプション（-Dsun.java2d.uiScale）を指定することによって
@rem 見えるようになる場合があります。1.0は１００％を示しています。
@rem １５０％にしたい場合は1.5と設定してください。
@rem java -Dsun.java2d.uiScale=1.0 MGFrame
