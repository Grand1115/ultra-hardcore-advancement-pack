execute if score @s uhap_advancements matches 0..9 run scoreboard players set @s uhap_rank 1
execute if score @s uhap_advancements matches 10..24 run scoreboard players set @s uhap_rank 2
execute if score @s uhap_advancements matches 25..49 run scoreboard players set @s uhap_rank 3
execute if score @s uhap_advancements matches 50..74 run scoreboard players set @s uhap_rank 4
execute if score @s uhap_advancements matches 75..99 run scoreboard players set @s uhap_rank 5
execute if score @s uhap_advancements matches 100..149 run scoreboard players set @s uhap_rank 6
execute if score @s uhap_advancements matches 150..199 run scoreboard players set @s uhap_rank 7
execute if score @s uhap_advancements matches 200.. run scoreboard players set @s uhap_rank 8
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 1 run function uhap:rewards/rank_novice
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 2 run function uhap:rewards/rank_survivor
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 3 run function uhap:rewards/rank_adventurer
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 4 run function uhap:rewards/rank_veteran
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 5 run function uhap:rewards/rank_master
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 6 run function uhap:rewards/rank_elite
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 7 run function uhap:rewards/rank_grandmaster
execute if score @s uhap_rank > @s uhap_last_rank if score @s uhap_rank matches 8 run function uhap:rewards/rank_ultimate

scoreboard players operation @s uhap_last_rank = @s uhap_rank