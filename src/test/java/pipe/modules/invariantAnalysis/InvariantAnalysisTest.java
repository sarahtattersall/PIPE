package pipe.modules.invariantAnalysis;

import org.junit.Test;
import pipe.utilities.math.Matrix;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class InvariantAnalysisTest {

    @Test(timeout = 5000)
    public void testFindVectorsTerminatesAndReturnsExpectedPInvariants() {

        Matrix c = new Matrix(new int[][] {
            {-1, -1, 0, 1, 1},
            {-1, -1, 1, 1, 0}
        });

        InvariantAnalysis analysis = new InvariantAnalysis();

        Matrix invariants = analysis.findVectors(c.copy());

        assertEquals(5, invariants.getRowDimension());
        assertEquals(4, invariants.getColumnDimension());

        Set<String> expected = new HashSet<String>(
            Arrays.asList(
                "[1, 0, 0, 1, 0]",
                "[1, 0, 1, 0, 1]",
                "[0, 1, 0, 1, 0]",
                "[0, 1, 1, 0, 1]"
            )
        );

        Set<String> actual = new HashSet<String>();

        for (int j = 0; j < invariants.getColumnDimension(); j++) {

            int[] vector = new int[invariants.getRowDimension()];

            for (int i = 0; i < vector.length; i++) {
                vector[i] = invariants.get(i, j);
                assertTrue(vector[i] >= 0);
            }

            // Verify that C^T * y = 0.
            for (int i = 0; i < c.getRowDimension(); i++) {

                int sum = 0;

                for (int k = 0; k < vector.length; k++) {
                    sum += c.get(i, k) * vector[k];
                }

                assertEquals(0, sum);
            }

            actual.add(Arrays.toString(vector));
        }

        assertEquals(expected, actual);
        assertTrue(invariants.isCovered());
    }
}