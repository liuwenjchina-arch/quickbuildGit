#!/bin/sh
list_descendants ()
{
	local children=$(pgrep -P "$1")

	for pid in $children
	do
		list_descendants "$pid"
	done

	echo "$children"
}

kill $(list_descendants $1)
