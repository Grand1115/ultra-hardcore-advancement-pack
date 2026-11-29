execute unless score @s uhap_path_chosen matches 0 run tellraw @s {"text":"You have already chosen a path.","color":"red"}
execute unless score @s uhap_path_chosen matches 0 run return 1

scoreboard players set @s uhap_path 3
scoreboard players set @s uhap_path_chosen 1

title @s title {"text":"Farmer","color":"green"}
title @s subtitle {"text":"Good luck. Your journey begins now.","color":"yellow"}

tellraw @s {"text":"You have chosen the Farmer path.","color":"gold"}

function uhap:journal/update