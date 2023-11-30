#set text(size: 18pt) 
= Phase 3
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian,
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))

#set text(size: 12pt)
= Test Quality and Coverage
#line(length: 60%,stroke: luma(22))
We did not unit test the game loop class (P_Game) because it mostly consist of draw functions which can only be meaningfully evaluated visually. As for the classes we did test:  


\
= Findings
#line(length: 60%,stroke: luma(22))
Unit testing was not particularly useful since most elements of our code such as the score and player interactions were visually exposed by simply running the game.
