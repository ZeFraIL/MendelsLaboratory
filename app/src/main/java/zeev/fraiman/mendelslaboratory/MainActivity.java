package zeev.fraiman.mendelslaboratory;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioTrait, radioParent1, radioParent2;
    private Button buttonCross;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioTrait = findViewById(R.id.radioTrait);
        radioParent1 = findViewById(R.id.radioParent1);
        radioParent2 = findViewById(R.id.radioParent2);
        buttonCross = findViewById(R.id.buttonCross);
        textResult = findViewById(R.id.textResult);

        buttonCross.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performCrossing();
            }
        });
    }

    private void performCrossing() {
        // Determine the selected trait
        String trait = "Seed color";
        int selectedTraitId = radioTrait.getCheckedRadioButtonId();
        if (selectedTraitId == R.id.radioShape) {
            trait = "Seed shape";
        }

        // Get parent genotypes
        String genotype1 = getSelectedGenotype(radioParent1);
        String genotype2 = getSelectedGenotype(radioParent2);

        // Create Punnett square
        String[][] punnett = new String[2][2];
        String[] gametes1 = getGametes(genotype1);
        String[] gametes2 = getGametes(genotype2);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                punnett[i][j] = combineGametes(gametes1[i], gametes2[j]);
            }
        }

        // Phenotype count
        int dominantCount = 0;
        int recessiveCount = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (punnett[i][j].contains("A")) {
                    dominantCount++;
                } else {
                    recessiveCount++;
                }
            }
        }

        // Offspring generation
        StringBuilder offspring = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            double rand = random.nextDouble();
            if (rand < (double) dominantCount / 4) {
                offspring.append("🟡 Yellow seed\n");
            } else {
                offspring.append("🟢 Green seed\n");
            }
        }

        // Formulate result for the main screen
        StringBuilder result = new StringBuilder();
        result.append("Trait: ").append(trait).append("\n");
        result.append("Parent 1: ").append(genotype1).append("\n");
        result.append("Parent 2: ").append(genotype2).append("\n\n");
        result.append("Phenotypes:\n");
        result.append("🟡 Yellow: ").append(dominantCount).append(" of 4 (")
                .append((dominantCount * 25)).append("%)\n");
        result.append("🟢 Green: ").append(recessiveCount).append(" of 4 (")
                .append((recessiveCount * 25)).append("%)\n\n");
        result.append("Offspring:\n").append(offspring.toString());

        textResult.setText(result.toString());

        // Create AlertDialog with Punnett square
        showPunnettTable(punnett, gametes1, gametes2);
    }

    private void showPunnettTable(String[][] punnett, String[] gametes1, String[] gametes2) {
        // Create custom layout
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_punnett, null);

        // Find all table elements
        TextView header1 = dialogView.findViewById(R.id.header1);
        TextView header2 = dialogView.findViewById(R.id.header2);
        TextView row1_label = dialogView.findViewById(R.id.row1_label);
        TextView row2_label = dialogView.findViewById(R.id.row2_label);
        TextView cell11 = dialogView.findViewById(R.id.cell11);
        TextView cell12 = dialogView.findViewById(R.id.cell12);
        TextView cell21 = dialogView.findViewById(R.id.cell21);
        TextView cell22 = dialogView.findViewById(R.id.cell22);
        Button btnClose = dialogView.findViewById(R.id.btnClose);

        // Set gametes
        header1.setText(gametes2[0]);
        header2.setText(gametes2[1]);
        row1_label.setText(gametes1[0]);
        row2_label.setText(gametes1[1]);

        // Set cell values and colors
        cell11.setText(punnett[0][0]);
        setColorByGenotype(cell11, punnett[0][0]);
        cell11.setOnClickListener(v -> showGenotypeDescription(punnett[0][0]));

        cell12.setText(punnett[0][1]);
        setColorByGenotype(cell12, punnett[0][1]);
        cell12.setOnClickListener(v -> showGenotypeDescription(punnett[0][1]));

        cell21.setText(punnett[1][0]);
        setColorByGenotype(cell21, punnett[1][0]);
        cell21.setOnClickListener(v -> showGenotypeDescription(punnett[1][0]));

        cell22.setText(punnett[1][1]);
        setColorByGenotype(cell22, punnett[1][1]);
        cell22.setOnClickListener(v -> showGenotypeDescription(punnett[1][1]));

        // Create AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();

        // Close button handler
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }

    private void setColorByGenotype(TextView textView, String genotype) {
        // Set colors based on genotype
        if (genotype.equals("AA")) {
            textView.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
        } else if (genotype.equals("Aa") || genotype.equals("aA")) {
            textView.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
        } else if (genotype.equals("aa")) {
            textView.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
        }
    }

    private void showGenotypeDescription(String genotype) {
        String description = "";
        String title = "Genotype: " + genotype;

        switch (genotype) {
            case "AA":
                description = "Homozygous dominant genotype\n" +
                        "Phenotype: yellow seeds\n" +
                        "Both alleles are dominant";
                break;
            case "Aa":
            case "aA":
                description = "Heterozygous genotype\n" +
                        "Phenotype: yellow seeds (dominant trait)\n" +
                        "One dominant and one recessive allele";
                break;
            case "aa":
                description = "Homozygous recessive genotype\n" +
                        "Phenotype: green seeds\n" +
                        "Both alleles are recessive";
                break;
            default:
                description = "Unknown genotype";
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title)
                .setMessage(description)
                .setPositiveButton("OK", null)
                .show();
    }

    private String getSelectedGenotype(RadioGroup group) {
        int selectedId = group.getCheckedRadioButtonId();
        RadioButton radioButton = findViewById(selectedId);
        return radioButton.getText().toString();
    }

    private String[] getGametes(String genotype) {
        switch (genotype) {
            case "AA": return new String[]{"A", "A"};
            case "Aa": return new String[]{"A", "a"};
            case "aa": return new String[]{"a", "a"};
            default: return new String[]{"?", "?"}; // Should not happen with current UI
        }
    }

    private String combineGametes(String g1, String g2) {
        // Sort so that Aa and aA are the same
        if (g1.equals("a") && g2.equals("A")) {
            return "Aa";
        } else if (g1.equals("A") && g2.equals("a")) {
            return "Aa";
        } else {
            return g1 + g2;
        }
    }
}
