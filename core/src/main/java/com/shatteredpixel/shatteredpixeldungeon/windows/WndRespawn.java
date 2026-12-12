/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.ui.Icons;
import com.watabou.noosa.Game;

public class WndRespawn extends WndOptions {

	//non-null while a respawn prompt is pending, used to stop the game from
	//deleting the run or submitting it to rankings before the player decides
	public static Object instance;

	private final Object cause;

	public WndRespawn( Object cause ) {

		super( Icons.get(Icons.WARNING),
				Messages.titleCase(Messages.get(WndRespawn.class, "title")),
				Messages.get(WndRespawn.class, "message"),
				Messages.get(WndRespawn.class, "respawn"),
				Messages.get(WndRespawn.class, "give_up") );

		this.cause = cause;
		instance = this;
	}

	@Override
	protected void onSelect( int index ) {
		instance = null;
		if (index == 0) {
			InterlevelScene.mode = InterlevelScene.Mode.RESPAWN;
			Game.switchScene( InterlevelScene.class );
		} else {
			Dungeon.hero.confirmDeath( cause );
		}
	}

	@Override
	public void destroy() {
		super.destroy();
		instance = null;
	}

	@Override
	public void onBackPressed() {
	}
}
