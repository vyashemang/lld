package adapter;

import adapter.adapters.SquarePegAdapters;
import adapter.round.RoundHole;
import adapter.round.RoundPeg;
import adapter.square.SquarePeg;

public class Demo {
    public static void main(String[] args) {

        RoundHole hole = new RoundHole(5);
        RoundPeg peg = new RoundPeg(5);

        if(hole.fits(peg)) {
            System.out.println("round peg fits rount hole r5.");
        }

        SquarePeg speg = new SquarePeg(2);
        SquarePeg lpeg = new SquarePeg(20);

        SquarePegAdapters smallPegAdapters = new SquarePegAdapters(speg);
        SquarePegAdapters largePegAdapters = new SquarePegAdapters(lpeg);

        if(hole.fits(smallPegAdapters)) {
            System.out.println("Square peg w2 fits round hole r5.");
        }

        if (hole.fits(largePegAdapters)) {
            System.out.println("Square peg w20 does not fit into round hole r5.");
        }

    }
}
