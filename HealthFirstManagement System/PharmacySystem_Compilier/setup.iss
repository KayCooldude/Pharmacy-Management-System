[Setup]
AppName=HealthFirst Management System
AppVersion=1.0
DefaultDirName={pf}\PharmacySystem
DefaultGroupName=PharmacySystem
OutputDir=output
OutputBaseFilename=HealthSetup
Compression=lzma
SolidCompression=yes

[Files]
Source: "HealthFirst_Management_System.jar"; DestDir: "{app}"
Source: "lib\*"; DestDir: "{app}\lib"; Flags: recursesubdirs createallsubdirs
Source: "Dump20260528.sql"; DestDir: "{app}"

[Icons]
Name: "{group}\HealthFirst_Management_System"; Filename: "{app}\run.bat"
Name: "{commondesktop}\HealthFirst_Management_System"; Filename: "{app}\run.bat"

[Run]
Filename: "javaw.exe"; Parameters: "-jar ""{app}\HealthFirst_Management_System.jar"""; Flags: nowait postinstall skipifsilent

[Code]
procedure CreateRunBat;
var
  FileName: string;
begin
  FileName := ExpandConstant('{app}\run.bat');

  SaveStringToFile(
    FileName,
    'java -jar "' + ExpandConstant('{app}\HealthFirst_Management_System.jar') + '"',
    False
  );
end;

procedure CurStepChanged(CurStep: TSetupStep);
begin
  if CurStep = ssInstall then
    CreateRunBat;
end;