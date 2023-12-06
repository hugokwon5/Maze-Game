#set page(margin: (x: 18pt, y: 14pt))
#set text(size: 13pt) 
= Assignment 4
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))

#set text(size: 12pt)
= Smells
#line(length: 50%,stroke: luma(22))


#table(columns: (auto,auto), stroke: none,[== Lack of documentation
In its previous state, it was hard to understand what each line other than trailLength++'s purpose
in increasing the trail length was. To correct the smell, we added comments explaining why its structured as such
so that it'll be easier for others to know how to change it. Also tempx was changed to allocatex since temp is more associated with swapping.],
[#figure(image("Smell1.png",height: 20%), caption: "commit 38cf1d4")],

[== High coupling
Before adding textures, we would have to change property of rectangle() and then render
which would object rendering depend on the order in which properties were changed. With the image function, we could render on that tile whenever we wanted.
],[#figure(image("Smell2.png",height: 20%), caption: "commit 99cde47")],


[== Confusing class hierachy
Our original UML was very complicated and relied on superficial structuring methods. We swapped it for a much simpler grid based system where we slowly extracted functionality out of P_Game into their own classes such as P_Enemies and P_Player.
],[#figure(image("Smell3.png",height: 15%), caption: "commit b7fc864")],


[== Classes doing too much
Enemies were original manually placed from P_Game, but we found a recursive method for spawning and put into a more appropiate class, P_Enemies.
],[#figure(image("Smell4.png",height: 15%), caption: "commit 73b277a")]


)

