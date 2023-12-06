#set text(size: 18pt) 
= Assignment 4
#set text(size: 12pt, fill: luma(122))
Hugo Kwon, Shervin Khamooshian
#set text(size: 14pt,fill: luma(2))
#line(length: 100%,stroke: luma(22))

#set text(size: 10pt)
= Smells
#line(length: 60%,stroke: luma(22))


#table(columns: (auto,auto),[== Lack of documentation
In its previous state, it was hard to understand what each line other than trailLength++'s purpose
in increasing the trail length. To correct the smell, we added comments explaining why its structured as such
so that it'll be easier for others to know how to change it. Also tempx was changed to allocatex since temp is more associated with swapping.],
[#image("Smell1.png")]
)

