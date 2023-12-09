#set text(size: 18pt) 
= Phase 4 Report
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian,
Chris Gutwin, Sam Nygard
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))


= The Game
#line(length: 60%,stroke: luma(22))


\
= Tutorial
#line(length: 60%,stroke: luma(22))

#set text(size: 10pt)
== Start

#figure(image("Startmenu.png",height: 25%), caption: "When opening the executable you are greeted to a start menu
Game starts immediately after pressing 1")

#figure(image("Pausemenu.png",height: 25%), caption: "Pressing P pauses game and shows controls")



== Goal
#figure(image("NextLevel.png",height: 25%), caption: "The goal of each level is to maximize your score and collect all the coal (see figure 1) until the next level exit appears")




== Features
#figure(image("Enemy.png",height: 25%), caption: "If an enemy touches the player it instantly ends the game")


#figure(image("Puddle.png",height: 25%), caption: "Puddles decrease score, if score goes below the game ends")

#figure(image("Supercoal.png",height: 25%), caption: "Super coal increases score by 50 instead of 10")


#figure(image("Trail.png",height: 25%), caption: "Collecting coal increases the fire trail length of the player which can damage enemies")