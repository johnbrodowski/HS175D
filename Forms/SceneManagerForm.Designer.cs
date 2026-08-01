namespace HS175D
{
    partial class SceneManagerForm
    {
        private System.ComponentModel.IContainer components = null;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null)) components.Dispose();
            base.Dispose(disposing);
        }

        private void InitializeComponent()
        {
            this.lblScene = new System.Windows.Forms.Label();
            this.txtSceneFilter = new System.Windows.Forms.TextBox();
            this.btnRefreshScene = new System.Windows.Forms.Button();
            this.lblCategory = new System.Windows.Forms.Label();
            this.cboCategory = new System.Windows.Forms.ComboBox();
            this.btnCopyList = new System.Windows.Forms.Button();
            this.lstScene = new System.Windows.Forms.ListBox();
            this.btnDestroySel = new System.Windows.Forms.Button();
            this.btnDestroyAll = new System.Windows.Forms.Button();
            this.btnCullDeer = new System.Windows.Forms.Button();
            this.btnCullVehicles = new System.Windows.Forms.Button();
            this.btnCullPeople = new System.Windows.Forms.Button();
            this.btnUseAsTarget = new System.Windows.Forms.Button();
            this.lblAssets = new System.Windows.Forms.Label();
            this.txtAssetFilter = new System.Windows.Forms.TextBox();
            this.btnRefreshAssets = new System.Windows.Forms.Button();
            this.lstAssets = new System.Windows.Forms.ListBox();
            this.lblSpawnName = new System.Windows.Forms.Label();
            this.txtSpawnName = new System.Windows.Forms.TextBox();
            this.lblCount = new System.Windows.Forms.Label();
            this.numCount = new System.Windows.Forms.NumericUpDown();
            this.chkNearDrone = new System.Windows.Forms.CheckBox();
            this.lblXYZ = new System.Windows.Forms.Label();
            this.txtX = new System.Windows.Forms.TextBox();
            this.txtY = new System.Windows.Forms.TextBox();
            this.txtZ = new System.Windows.Forms.TextBox();
            this.lblScaleField = new System.Windows.Forms.Label();
            this.txtScale = new System.Windows.Forms.TextBox();
            this.chkBlueprint = new System.Windows.Forms.CheckBox();
            this.btnSpawn = new System.Windows.Forms.Button();
            this.lblStatus = new System.Windows.Forms.Label();
            ((System.ComponentModel.ISupportInitialize)(this.numCount)).BeginInit();
            this.SuspendLayout();
            //
            // lblScene
            //
            this.lblScene.AutoSize = true;
            this.lblScene.Location = new System.Drawing.Point(12, 10);
            this.lblScene.Name = "lblScene";
            this.lblScene.Size = new System.Drawing.Size(200, 15);
            this.lblScene.Text = "Scene objects (plain text search):";
            //
            // txtSceneFilter
            //
            this.txtSceneFilter.Location = new System.Drawing.Point(12, 30);
            this.txtSceneFilter.Name = "txtSceneFilter";
            this.txtSceneFilter.Size = new System.Drawing.Size(232, 23);
            this.txtSceneFilter.TabIndex = 0;
            //
            // btnRefreshScene
            //
            this.btnRefreshScene.Location = new System.Drawing.Point(250, 29);
            this.btnRefreshScene.Name = "btnRefreshScene";
            this.btnRefreshScene.Size = new System.Drawing.Size(88, 26);
            this.btnRefreshScene.TabIndex = 1;
            this.btnRefreshScene.Text = "Refresh";
            this.btnRefreshScene.Click += new System.EventHandler(this.btnRefreshScene_Click);
            //
            // lblCategory
            //
            this.lblCategory.AutoSize = true;
            this.lblCategory.Location = new System.Drawing.Point(12, 61);
            this.lblCategory.Name = "lblCategory";
            this.lblCategory.Size = new System.Drawing.Size(58, 15);
            this.lblCategory.Text = "Category:";
            //
            // cboCategory
            //
            this.cboCategory.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.cboCategory.FormattingEnabled = true;
            this.cboCategory.Location = new System.Drawing.Point(76, 58);
            this.cboCategory.Name = "cboCategory";
            this.cboCategory.Size = new System.Drawing.Size(150, 23);
            this.cboCategory.TabIndex = 20;
            this.cboCategory.SelectedIndexChanged += new System.EventHandler(this.cboCategory_SelectedIndexChanged);
            //
            // btnCopyList
            //
            this.btnCopyList.Location = new System.Drawing.Point(236, 58);
            this.btnCopyList.Name = "btnCopyList";
            this.btnCopyList.Size = new System.Drawing.Size(102, 23);
            this.btnCopyList.TabIndex = 22;
            this.btnCopyList.Text = "📋 Copy list";
            this.btnCopyList.Click += new System.EventHandler(this.btnCopyList_Click);
            //
            // lstScene
            //
            this.lstScene.Font = new System.Drawing.Font("Consolas", 9F);
            this.lstScene.FormattingEnabled = true;
            this.lstScene.ItemHeight = 15;
            this.lstScene.Location = new System.Drawing.Point(12, 90);
            this.lstScene.Name = "lstScene";
            this.lstScene.SelectionMode = System.Windows.Forms.SelectionMode.MultiExtended;
            this.lstScene.Size = new System.Drawing.Size(326, 304);
            this.lstScene.TabIndex = 2;
            //
            // btnDestroySel
            //
            this.btnDestroySel.Location = new System.Drawing.Point(12, 406);
            this.btnDestroySel.Name = "btnDestroySel";
            this.btnDestroySel.Size = new System.Drawing.Size(160, 28);
            this.btnDestroySel.TabIndex = 3;
            this.btnDestroySel.Text = "✕ Destroy selected";
            this.btnDestroySel.Click += new System.EventHandler(this.btnDestroySel_Click);
            //
            // btnDestroyAll
            //
            this.btnDestroyAll.Location = new System.Drawing.Point(178, 406);
            this.btnDestroyAll.Name = "btnDestroyAll";
            this.btnDestroyAll.Size = new System.Drawing.Size(160, 28);
            this.btnDestroyAll.TabIndex = 4;
            this.btnDestroyAll.Text = "✕ Destroy all listed";
            this.btnDestroyAll.Click += new System.EventHandler(this.btnDestroyAll_Click);
            //
            // btnCullDeer
            //
            this.btnCullDeer.Location = new System.Drawing.Point(12, 438);
            this.btnCullDeer.Name = "btnCullDeer";
            this.btnCullDeer.Size = new System.Drawing.Size(104, 28);
            this.btnCullDeer.TabIndex = 5;
            this.btnCullDeer.Text = "🦌 Cull deer";
            this.btnCullDeer.Click += new System.EventHandler(this.btnCullDeer_Click);
            //
            // btnCullVehicles
            //
            this.btnCullVehicles.Location = new System.Drawing.Point(122, 438);
            this.btnCullVehicles.Name = "btnCullVehicles";
            this.btnCullVehicles.Size = new System.Drawing.Size(104, 28);
            this.btnCullVehicles.TabIndex = 6;
            this.btnCullVehicles.Text = "🚗 Cull cars";
            this.btnCullVehicles.Click += new System.EventHandler(this.btnCullVehicles_Click);
            //
            // btnCullPeople
            //
            this.btnCullPeople.Location = new System.Drawing.Point(232, 438);
            this.btnCullPeople.Name = "btnCullPeople";
            this.btnCullPeople.Size = new System.Drawing.Size(106, 28);
            this.btnCullPeople.TabIndex = 7;
            this.btnCullPeople.Text = "🚶 Cull people";
            this.btnCullPeople.Click += new System.EventHandler(this.btnCullPeople_Click);
            //
            // btnUseAsTarget
            //
            this.btnUseAsTarget.Location = new System.Drawing.Point(12, 470);
            this.btnUseAsTarget.Name = "btnUseAsTarget";
            this.btnUseAsTarget.Size = new System.Drawing.Size(326, 28);
            this.btnUseAsTarget.TabIndex = 21;
            this.btnUseAsTarget.Text = "🎯 Use as target (sim ground truth - testing only)";
            this.btnUseAsTarget.Click += new System.EventHandler(this.btnUseAsTarget_Click);
            //
            // lblAssets
            //
            this.lblAssets.AutoSize = true;
            this.lblAssets.Location = new System.Drawing.Point(356, 10);
            this.lblAssets.Name = "lblAssets";
            this.lblAssets.Size = new System.Drawing.Size(200, 15);
            this.lblAssets.Text = "Spawnable assets (substring filter):";
            //
            // txtAssetFilter
            //
            this.txtAssetFilter.Location = new System.Drawing.Point(356, 30);
            this.txtAssetFilter.Name = "txtAssetFilter";
            this.txtAssetFilter.Size = new System.Drawing.Size(250, 23);
            this.txtAssetFilter.TabIndex = 8;
            //
            // btnRefreshAssets
            //
            this.btnRefreshAssets.Location = new System.Drawing.Point(612, 29);
            this.btnRefreshAssets.Name = "btnRefreshAssets";
            this.btnRefreshAssets.Size = new System.Drawing.Size(100, 26);
            this.btnRefreshAssets.TabIndex = 9;
            this.btnRefreshAssets.Text = "List assets";
            this.btnRefreshAssets.Click += new System.EventHandler(this.btnRefreshAssets_Click);
            //
            // lstAssets
            //
            this.lstAssets.Font = new System.Drawing.Font("Consolas", 9F);
            this.lstAssets.FormattingEnabled = true;
            this.lstAssets.ItemHeight = 15;
            this.lstAssets.Location = new System.Drawing.Point(356, 62);
            this.lstAssets.Name = "lstAssets";
            this.lstAssets.Size = new System.Drawing.Size(356, 154);
            this.lstAssets.TabIndex = 10;
            //
            // lblSpawnName
            //
            this.lblSpawnName.AutoSize = true;
            this.lblSpawnName.Location = new System.Drawing.Point(356, 227);
            this.lblSpawnName.Name = "lblSpawnName";
            this.lblSpawnName.Size = new System.Drawing.Size(44, 15);
            this.lblSpawnName.Text = "Name:";
            //
            // txtSpawnName
            //
            this.txtSpawnName.Location = new System.Drawing.Point(410, 224);
            this.txtSpawnName.Name = "txtSpawnName";
            this.txtSpawnName.Size = new System.Drawing.Size(150, 23);
            this.txtSpawnName.TabIndex = 11;
            //
            // lblCount
            //
            this.lblCount.AutoSize = true;
            this.lblCount.Location = new System.Drawing.Point(570, 227);
            this.lblCount.Name = "lblCount";
            this.lblCount.Size = new System.Drawing.Size(42, 15);
            this.lblCount.Text = "Count:";
            //
            // numCount
            //
            this.numCount.Location = new System.Drawing.Point(616, 224);
            this.numCount.Maximum = new decimal(new int[] { 200, 0, 0, 0 });
            this.numCount.Minimum = new decimal(new int[] { 1, 0, 0, 0 });
            this.numCount.Name = "numCount";
            this.numCount.Size = new System.Drawing.Size(60, 23);
            this.numCount.TabIndex = 12;
            this.numCount.Value = new decimal(new int[] { 1, 0, 0, 0 });
            //
            // chkNearDrone
            //
            this.chkNearDrone.AutoSize = true;
            this.chkNearDrone.Checked = true;
            this.chkNearDrone.CheckState = System.Windows.Forms.CheckState.Checked;
            this.chkNearDrone.Location = new System.Drawing.Point(356, 254);
            this.chkNearDrone.Name = "chkNearDrone";
            this.chkNearDrone.Size = new System.Drawing.Size(240, 19);
            this.chkNearDrone.TabIndex = 13;
            this.chkNearDrone.Text = "Place near drone, on the ground (z=0)";
            //
            // lblXYZ
            //
            this.lblXYZ.AutoSize = true;
            this.lblXYZ.Location = new System.Drawing.Point(356, 283);
            this.lblXYZ.Name = "lblXYZ";
            this.lblXYZ.Size = new System.Drawing.Size(110, 15);
            this.lblXYZ.Text = "or X / Y / Z (NED):";
            //
            // txtX
            //
            this.txtX.Location = new System.Drawing.Point(470, 280);
            this.txtX.Name = "txtX";
            this.txtX.Size = new System.Drawing.Size(74, 23);
            this.txtX.TabIndex = 14;
            this.txtX.Text = "0";
            //
            // txtY
            //
            this.txtY.Location = new System.Drawing.Point(548, 280);
            this.txtY.Name = "txtY";
            this.txtY.Size = new System.Drawing.Size(74, 23);
            this.txtY.TabIndex = 15;
            this.txtY.Text = "0";
            //
            // txtZ
            //
            this.txtZ.Location = new System.Drawing.Point(626, 280);
            this.txtZ.Name = "txtZ";
            this.txtZ.Size = new System.Drawing.Size(74, 23);
            this.txtZ.TabIndex = 16;
            this.txtZ.Text = "0";
            //
            // lblScaleField
            //
            this.lblScaleField.AutoSize = true;
            this.lblScaleField.Location = new System.Drawing.Point(356, 313);
            this.lblScaleField.Name = "lblScaleField";
            this.lblScaleField.Size = new System.Drawing.Size(38, 15);
            this.lblScaleField.Text = "Scale:";
            //
            // txtScale
            //
            this.txtScale.Location = new System.Drawing.Point(410, 310);
            this.txtScale.Name = "txtScale";
            this.txtScale.Size = new System.Drawing.Size(60, 23);
            this.txtScale.TabIndex = 17;
            this.txtScale.Text = "1";
            //
            // chkBlueprint
            //
            this.chkBlueprint.AutoSize = true;
            this.chkBlueprint.Location = new System.Drawing.Point(490, 312);
            this.chkBlueprint.Name = "chkBlueprint";
            this.chkBlueprint.Size = new System.Drawing.Size(160, 19);
            this.chkBlueprint.TabIndex = 18;
            this.chkBlueprint.Text = "Asset is a blueprint";
            //
            // btnSpawn
            //
            this.btnSpawn.Location = new System.Drawing.Point(356, 340);
            this.btnSpawn.Name = "btnSpawn";
            this.btnSpawn.Size = new System.Drawing.Size(356, 30);
            this.btnSpawn.TabIndex = 19;
            this.btnSpawn.Text = "➕ Spawn";
            this.btnSpawn.Click += new System.EventHandler(this.btnSpawn_Click);
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Location = new System.Drawing.Point(12, 508);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(300, 15);
            this.lblStatus.Text = "Ready. Refresh to list the running level's actors.";
            //
            // SceneManagerForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(726, 536);
            this.Controls.Add(this.lblScene);
            this.Controls.Add(this.txtSceneFilter);
            this.Controls.Add(this.btnRefreshScene);
            this.Controls.Add(this.lblCategory);
            this.Controls.Add(this.cboCategory);
            this.Controls.Add(this.btnCopyList);
            this.Controls.Add(this.lstScene);
            this.Controls.Add(this.btnDestroySel);
            this.Controls.Add(this.btnDestroyAll);
            this.Controls.Add(this.btnCullDeer);
            this.Controls.Add(this.btnCullVehicles);
            this.Controls.Add(this.btnCullPeople);
            this.Controls.Add(this.btnUseAsTarget);
            this.Controls.Add(this.lblAssets);
            this.Controls.Add(this.txtAssetFilter);
            this.Controls.Add(this.btnRefreshAssets);
            this.Controls.Add(this.lstAssets);
            this.Controls.Add(this.lblSpawnName);
            this.Controls.Add(this.txtSpawnName);
            this.Controls.Add(this.lblCount);
            this.Controls.Add(this.numCount);
            this.Controls.Add(this.chkNearDrone);
            this.Controls.Add(this.lblXYZ);
            this.Controls.Add(this.txtX);
            this.Controls.Add(this.txtY);
            this.Controls.Add(this.txtZ);
            this.Controls.Add(this.lblScaleField);
            this.Controls.Add(this.txtScale);
            this.Controls.Add(this.chkBlueprint);
            this.Controls.Add(this.btnSpawn);
            this.Controls.Add(this.lblStatus);
            this.MinimizeBox = false;
            this.Name = "SceneManagerForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "AirSim Scene Manager";
            ((System.ComponentModel.ISupportInitialize)(this.numCount)).EndInit();
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        private System.Windows.Forms.Label lblScene;
        private System.Windows.Forms.TextBox txtSceneFilter;
        private System.Windows.Forms.Button btnRefreshScene;
        private System.Windows.Forms.Label lblCategory;
        private System.Windows.Forms.ComboBox cboCategory;
        private System.Windows.Forms.Button btnCopyList;
        private System.Windows.Forms.ListBox lstScene;
        private System.Windows.Forms.Button btnDestroySel;
        private System.Windows.Forms.Button btnDestroyAll;
        private System.Windows.Forms.Button btnCullDeer;
        private System.Windows.Forms.Button btnCullVehicles;
        private System.Windows.Forms.Button btnCullPeople;
        private System.Windows.Forms.Button btnUseAsTarget;
        private System.Windows.Forms.Label lblAssets;
        private System.Windows.Forms.TextBox txtAssetFilter;
        private System.Windows.Forms.Button btnRefreshAssets;
        private System.Windows.Forms.ListBox lstAssets;
        private System.Windows.Forms.Label lblSpawnName;
        private System.Windows.Forms.TextBox txtSpawnName;
        private System.Windows.Forms.Label lblCount;
        private System.Windows.Forms.NumericUpDown numCount;
        private System.Windows.Forms.CheckBox chkNearDrone;
        private System.Windows.Forms.Label lblXYZ;
        private System.Windows.Forms.TextBox txtX;
        private System.Windows.Forms.TextBox txtY;
        private System.Windows.Forms.TextBox txtZ;
        private System.Windows.Forms.Label lblScaleField;
        private System.Windows.Forms.TextBox txtScale;
        private System.Windows.Forms.CheckBox chkBlueprint;
        private System.Windows.Forms.Button btnSpawn;
        private System.Windows.Forms.Label lblStatus;
    }
}
